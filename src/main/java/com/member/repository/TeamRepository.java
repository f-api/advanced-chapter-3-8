package com.member.repository;

import com.member.entity.Team;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeamRepository extends JpaRepository<Team, Long> {
    default Team getTeam() {
        return findById(1L)
                .orElseGet(() -> save(new Team("테스트팀")));
    }
}
