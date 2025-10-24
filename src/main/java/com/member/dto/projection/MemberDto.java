package com.member.dto.projection;

import lombok.Getter;

@Getter
public class MemberDto {
    private final String username;
    private final String teamName;

    public MemberDto(String username, String teamName) {
        this.username = username;
        this.teamName = teamName;
    }
}
