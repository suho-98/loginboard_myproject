package com.min.edu.member;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/member")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    @PostMapping("/join")
    public Member join(@RequestBody Member member) {
        return memberService.join(member);
    }

    @PostMapping("/login")
    public String login(@RequestBody Member member) {
        Member loginMember = memberService.login(member.getLoginId(), member.getPassword());

        if (loginMember != null) {
            return loginMember.getNickname() + "님 로그인 성공";
        }

        return "로그인 실패";
    }
}