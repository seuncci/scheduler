package com.example.scheduler.domain.member.controller;

import com.example.scheduler.domain.member.dto.MemberSignupRequest;
import com.example.scheduler.domain.member.service.MemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/members")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    @PostMapping("/signup")
    public void signUp(@Valid @RequestBody MemberSignupRequest request) {
        memberService.signUp(request);
    }
}