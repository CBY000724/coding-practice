package com.example.querydsl01.repository;

import com.example.querydsl01.entity.Member;
import com.querydsl.jpa.impl.JPAQueryFactory;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static com.example.querydsl01.entity.QMember.member;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
class MemberRepositoryTest {

    @Autowired
    MemberRepository memberRepository;

    @Autowired
    JPAQueryFactory queryFactory;

    @Test
    void 전체조회() {
        // given
        memberRepository.save(new Member("kim", 20));
        memberRepository.save(new Member("lee", 30));

        // when
        List<Member> result = queryFactory
                .selectFrom(member)
                .fetch();

        // then
        assertThat(result).hasSize(2);
        assertThat(result)
                .extracting("name")
                .containsExactlyInAnyOrder("kim", "lee");
    }

    @Test
    void 단건조회() {
        // given
        Member saved = new Member("kim", 20);
        saved = memberRepository.save(saved);

        // when
        Member result = queryFactory
                .selectFrom(member)
                .where(member.id.eq(saved.getId()))
                .fetchOne();

        // then
        assertThat(result.getName()).isEqualTo("kim");
    }

    @Test
    void 조건조회() {
        // given
        memberRepository.save(new Member("kim", 20));
        memberRepository.save(new Member("lee", 30));
        memberRepository.save(new Member("park", 40));

        // when
        List<Member> result = queryFactory
                .selectFrom(member)
                .where(member.age.goe(30))
                .fetch();

        // then
        assertThat(result).hasSize(2);
        assertThat(result)
                .extracting("name")
                .containsExactlyInAnyOrder("lee", "park");
    }

    @Test
    void 스프링데이터JPA_및_Querydsl_사용자정의_리포지토리_연동_테스트() {
        // given
        memberRepository.save(new Member("kim", 20));
        memberRepository.save(new Member("lee", 30));
        memberRepository.save(new Member("park", 40));

        // when - Spring Data JPA의 findAll()
        List<Member> allMembers = memberRepository.findAll();

        // when - QueryDSL Custom 메서드 findByAgeGoe()
        List<Member> result = memberRepository.findByAgeGoe(30);

        // then
        assertThat(allMembers).hasSize(3);
        assertThat(result).hasSize(2);
        assertThat(result)
                .extracting("name")
                .containsExactlyInAnyOrder("lee", "park");
    }
}