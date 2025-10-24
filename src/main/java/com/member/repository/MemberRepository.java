package com.member.repository;

import com.member.dto.projection.MemberDto;
import com.member.dto.projection.NicknameOnlyDto;
import com.member.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface MemberRepository extends JpaRepository<Member, Long> {

    @Query("SELECT m FROM Member m WHERE m.id < 10")
    List<Member> findByIdLessThan10();

    Optional<NicknameOnlyDto> findByNickname(String nickname);

    @Query("SELECT new com.member.dto.projection.MemberDto(m.nickname, t.name) " +
           "FROM Member m JOIN m.team t WHERE m.nickname = :nickname")
    Optional<MemberDto> findMemberDtoByNickname(@Param("nickname") String nickname);
}
