package com.example.scheduler.domain.member.service;

import com.example.scheduler.domain.member.dto.MemberSignupRequest;
import com.example.scheduler.domain.member.entity.Member;
import com.example.scheduler.domain.member.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;

    public void signUp(MemberSignupRequest request) {

        if (memberRepository.existsByUsername(request.getUsername())) {
            throw new IllegalArgumentException("이미 사용 중인 아이디입니다.");
        }

        if (memberRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("이미 사용 중인 이메일입니다.");
        }

        Member member = new Member(
                request.getUsername(),
                request.getPassword(),
                request.getEmail()
        );

        memberRepository.save(member);
    }
}