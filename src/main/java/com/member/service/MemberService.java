package com.member.service;

import com.member.dto.CreateMemberRequest;
import com.member.dto.CreateMemberResponse;
import com.member.dto.GetMemberResponse;
import com.member.dto.projection.MemberDto;
import com.member.dto.projection.NicknameOnlyDto;
import com.member.entity.Member;
import com.member.entity.Team;
import com.member.repository.MemberRepository;
import com.member.repository.TeamRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;
    private final TeamRepository teamRepository;

    @Transactional
    public CreateMemberResponse createMember(CreateMemberRequest request) {
        Team team = teamRepository.getTeam();
        Member member = new Member(request.getNickname(), team);
        Member savedMember = memberRepository.save(member);

        return new CreateMemberResponse(
                savedMember.getId(),
                savedMember.getNickname()
        );
    }

    @Transactional(readOnly = true)
    public List<GetMemberResponse> getAll() {
        List<Member> members = memberRepository.findByIdLessThan10();

        List<GetMemberResponse> dtos = new ArrayList<>();
        for (Member member : members) {
            dtos.add(
                    new GetMemberResponse(
                            member.getId(),
                            member.getNickname()
                    )
            );
        }
        return dtos;
    }

    @Transactional(readOnly = true)
    public String interfaceTest() {
        NicknameOnlyDto dto = memberRepository.findByNickname("Kim").orElseThrow(
                () -> new IllegalStateException("존재하지 않는 Nickname")
        );
        String string = "NicknameOnlyDto 확인: " + dto.getNickname();
        System.out.println(string);
        return string;
    }

    @Transactional(readOnly = true)
    public String classTest() {
        MemberDto dto = memberRepository.findMemberDtoByNickname("Kim").orElseThrow(
                () -> new IllegalStateException("존재하지 않는 Nickname")
        );
        String string = "MemberDto 확인\nusername: " + dto.getUsername() + "\nteamName: " + dto.getTeamName();
        System.out.println(string);
        return string;
    }
}
