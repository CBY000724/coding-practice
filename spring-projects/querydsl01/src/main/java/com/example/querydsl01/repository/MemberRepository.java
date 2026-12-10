package com.example.querydsl01.repository;

import com.example.querydsl01.entity.Member;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static com.example.querydsl01.entity.QMember.member;

@Repository
@RequiredArgsConstructor
public class MemberRepository {

    private final MemberJpaRepository memberJpaRepository;
    private final JPAQueryFactory queryFactory;

    // ===== Create =====
    public Member save(Member entity) {
        return memberJpaRepository.save(entity);
    }

    // ===== Read =====
    public Optional<Member> findById(Long id) {
        Member result = queryFactory
                .selectFrom(member)
                .where(member.id.eq(id))
                .fetchOne();
        return Optional.ofNullable(result);
    }

    public List<Member> findAll() {
        return queryFactory
                .selectFrom(member)
                .fetch();
    }

    public List<Member> findByAgeGoe(int age) {
        return queryFactory
                .select(member)
                .from(member)
                .where(member.age.goe(age))
                .fetch();
    }

    public List<Member> findByHeightBetween(Double minHeight, Double maxHeight) {
        return queryFactory
                .selectFrom(member)
                .where(
                        member.height.goe(minHeight),
                        member.height.loe(maxHeight)
                )
                .fetch();
    }

    public List<Member> findByBirthdayBetween(LocalDateTime from, LocalDateTime to) {
        return queryFactory
                .selectFrom(member)
                .where(
                        member.birthday.goe(from),
                        member.birthday.loe(to)
                )
                .fetch();
    }

    // ===== Update (변경감지 활용) =====
    public long updateById(Long id, String name, int age, Double height, LocalDateTime birthday) {
        return queryFactory
                .update(member)
                .set(member.name, name)
                .set(member.age, age)
                .set(member.height, height)
                .set(member.birthday, birthday)
                .where(member.id.eq(id))
                .execute();
    }

    // ===== Delete =====
    public long deleteById(Long id) {
        return queryFactory
                .delete(member)
                .where(member.id.eq(id))
                .execute();
    }
}

