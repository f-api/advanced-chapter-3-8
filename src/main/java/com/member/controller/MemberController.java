package com.member.controller;

import com.member.dto.CreateMemberRequest;
import com.member.dto.CreateMemberResponse;
import com.member.dto.GetMemberResponse;
import com.member.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    @PostMapping("/members")
    public ResponseEntity<CreateMemberResponse> createMember(
            @RequestBody CreateMemberRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(memberService.createMember(request));
    }

    @GetMapping("/members")
    public ResponseEntity<List<GetMemberResponse>> getMembers() {
        return ResponseEntity.status(HttpStatus.OK).body(memberService.getAll());
    }


    @GetMapping("/interface")
    public ResponseEntity<String> getInterfaceTest() {
        String s = memberService.interfaceTest();
        return ResponseEntity.status(HttpStatus.OK).body(s);
    }

    @GetMapping("/class")
    public ResponseEntity<String> getClassTest() {
        String s = memberService.classTest();
        return ResponseEntity.status(HttpStatus.OK).body(s);
    }
}
