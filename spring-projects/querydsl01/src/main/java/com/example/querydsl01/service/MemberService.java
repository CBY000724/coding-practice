package com.example.querydsl01.service;

import com.example.querydsl01.entity.Member;
import com.example.querydsl01.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MemberService {

    private final MemberRepository memberRepository;

    @Transactional
    public void initData() {
        memberRepository.save(new Member("kim", 20, 175.5, LocalDateTime.of(2006, 5, 15, 0, 0)));
        memberRepository.save(new Member("lee", 30, 180.0, LocalDateTime.of(1996, 3, 20, 0, 0)));
        memberRepository.save(new Member("park", 40, 168.3, LocalDateTime.of(1986, 11, 10, 0, 0)));
    }

    // ===== Create =====
    @Transactional
    public Member create(String name, int age, Double height, LocalDateTime birthday) {
        Member member = new Member(name, age, height, birthday);
        return memberRepository.save(member);
    }

    // ===== Read =====
    public Member findById(Long id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Member not found. id=" + id));
    }

    public List<Member> findAll() {
        return memberRepository.findAll();
    }

    public List<Member> search(int minAge) {
        return memberRepository.findByAgeGoe(minAge);
    }

    public List<Member> searchByHeight(Double minHeight, Double maxHeight) {
        return memberRepository.findByHeightBetween(minHeight, maxHeight);
    }

    public List<Member> searchByBirthday(LocalDateTime from, LocalDateTime to) {
        return memberRepository.findByBirthdayBetween(from, to);
    }

    // ===== Update =====
    @Transactional
    public long update(Long id, String name, int age, Double height, LocalDateTime birthday) {
        return memberRepository.updateById(id, name, age, height, birthday);
    }

    // ===== Delete =====
    @Transactional
    public long delete(Long id) {
        return memberRepository.deleteById(id);
    }
}
