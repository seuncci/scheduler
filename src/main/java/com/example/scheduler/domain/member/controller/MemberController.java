package com.example.scheduler.domain.member.controller;

import com.example.scheduler.domain.member.dto.MemberLoginRequest;
import com.example.scheduler.domain.member.dto.MemberResponse;
import com.example.scheduler.domain.member.dto.MemberSignupRequest;
import com.example.scheduler.domain.member.entity.Member;
import com.example.scheduler.domain.member.service.MemberService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/members")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    @PostMapping("/signup")
    public void signUp(@Valid @RequestBody MemberSignupRequest request) {
        memberService.signUp(request);
    }

    @PostMapping("/login")
    public void login(@Valid @RequestBody MemberLoginRequest request, HttpSession session) {
        Member member = memberService.login(request);

        session.setAttribute("LOGIN_MEMBER_ID", member.getId());
    }

    @GetMapping("/me")
    public MemberResponse me(HttpSession session) {
        Long memberId = (Long) session.getAttribute("LOGIN_MEMBER_ID");

        if (memberId == null) {
            throw new IllegalArgumentException("로그인이 필요합니다.");
        }

        Member member = memberService.findLoginMember(memberId);

        return new MemberResponse(member);
    }

    @PostMapping("/logout")
    public void logout(HttpSession session) {
        session.invalidate();
    }
}