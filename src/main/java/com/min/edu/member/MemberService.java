package com.min.edu.member;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;

    // 회원가입
    public Member join(Member member) {
        return memberRepository.save(member);
    }

    // 로그인
    public Member login(String loginId, String password) {
        Optional<Member> optionalMember = memberRepository.findByLoginId(loginId);

        if (optionalMember.isPresent()) {
            Member member = optionalMember.get();

            if (member.getPassword().equals(password)) {
                return member;
            }
        }

        return null;
    }
}