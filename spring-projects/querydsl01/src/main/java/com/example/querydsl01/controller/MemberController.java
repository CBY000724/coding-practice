package com.example.querydsl01.controller;

import com.example.querydsl01.entity.Member;
import com.example.querydsl01.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/members")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    // GET 호출 예: http://localhost:8080/members/init
    @GetMapping("/init")
    public String initData() {
        memberService.initData();
        return "ok";
    }

    // POST 호출 예: http://localhost:8080/members?name=kim&age=25&height=175.5&birthday=2001-05-15T00:00:00
    @PostMapping
    public Member create(@RequestParam String name,
            @RequestParam int age,
            @RequestParam(required = false) Double height,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss") LocalDateTime birthday) {
        return memberService.create(name, age, height, birthday);
    }

    // GET 호출 예: http://localhost:8080/members/1
    @GetMapping("/{id}")
    public Member findById(@PathVariable Long id) {
        return memberService.findById(id);
    }

    // GET 호출 예: http://localhost:8080/members
    @GetMapping
    public List<Member> findAll() {
        return memberService.findAll();
    }

    // GET 호출 예: http://localhost:8080/members/search?minAge=20
    @GetMapping("/search")
    public List<Member> search(@RequestParam int minAge) {
        return memberService.search(minAge);
    }

    // GET 호출 예: http://localhost:8080/members/search/height?min=170.0&max=185.0
    @GetMapping("/search/height")
    public List<Member> searchByHeight(@RequestParam Double min,
            @RequestParam Double max) {
        return memberService.searchByHeight(min, max);
    }

    // GET 호출 예: http://localhost:8080/members/search/birthday?from=1990-01-01T00:00:00&to=2000-12-31T23:59:59
    @GetMapping("/search/birthday")
    public List<Member> searchByBirthday(
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss") LocalDateTime from,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss") LocalDateTime to) {
        return memberService.searchByBirthday(from, to);
    }

    // PUT 호출 예: http://localhost:8080/members/1?name=kim&age=26&height=176.0&birthday=2001-05-15T00:00:00
    @PutMapping("/{id}")
    public String update(@PathVariable Long id,
            @RequestParam String name,
            @RequestParam int age,
            @RequestParam(required = false) Double height,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss") LocalDateTime birthday) {
        long count = memberService.update(id, name, age, height, birthday);
        return count > 0 ? "updated" : "not found";
    }

    // DELETE 호출 예: http://localhost:8080/members/1
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        long count = memberService.delete(id);
        return count > 0 ? "deleted" : "not found";
    }
}

/*
 * 
 * 윈도우 PowerShell에서는 기본 curl 명령어가 실제 cURL 프로그램이 아니라 PowerShell 내장
 * 별칭(Invoke-WebRequest)으로 동작하기 때문에, 파라미터 전달 방식이나 옵션 차이로 에러가 발생합니다.
 * 
 * 윈도우 PowerShell에서 정상 작동하도록 **curl.exe**를 명시한 명령어 가이드로 다시 정리해 드립니다.
 * 
 * Member CRUD API 실행 및 테스트 가이드 (Windows용)
 * 핵심: Windows PowerShell 환경에서는 반드시 **curl.exe**로 실행하셔야 에러 없이 정상 호출됩니다.
 * 
 * 1. 신규 회원 생성 (Create) - POST
 * 새로운 회원을 등록합니다.
 * 
 * powershell
 * curl.exe -X POST
 * "http://localhost:8080/members?name=hong&age=22&height=172.4&birthday=2004-08-10T00:00:00"
 * 결과 (JSON): 생성된 회원 객체 반환 (id 자동 발급)
 * 2. 회원 조회 (Read) - GET
 * ① 전체 회원 목록 조회
 * powershell
 * curl.exe -X GET "http://localhost:8080/members"
 * ② 회원 단건 조회 (ID로 조회)
 * powershell
 * curl.exe -X GET "http://localhost:8080/members/1"
 * ③ 초기 샘플 데이터 생성
 * powershell
 * curl.exe -X GET "http://localhost:8080/members/init"
 * 결과: ok
 * 3. 조건 검색 (QueryDSL Search) - GET
 * 쿼리스트링에 특수문자(&, :)가 포함되어 있으므로 반드시 URL을 큰따옴표("...")로 감싸주세요.
 * 
 * ① 특정 나이 이상 검색 (예: 25세 이상)
 * powershell
 * curl.exe -X GET "http://localhost:8080/members/search?minAge=25"
 * ② 키 범위 검색 (예: 170.0cm ~ 185.0cm)
 * powershell
 * curl.exe -X GET
 * "http://localhost:8080/members/search/height?min=170.0&max=185.0"
 * ③ 생일 기간 검색 (예: 1990년 ~ 2005년)
 * powershell
 * curl.exe -X GET
 * "http://localhost:8080/members/search/birthday?from=1990-01-01T00:00:00&to=2005-12-31T23:59:59"
 * 4. 회원 정보 수정 (Update) - PUT
 * ID가 1번인 회원의 이름, 나이, 키, 생일을 수정합니다.
 * 
 * powershell
 * curl.exe -X PUT
 * "http://localhost:8080/members/1?name=kim_updated&age=25&height=178.5&birthday=2001-05-15T00:00:00"
 * 결과: 성공 시 updated, 대상이 없으면 not found
 * 5. 회원 삭제 (Delete) - DELETE
 * ID가 1번인 회원을 삭제합니다.
 * 
 * powershell
 * curl.exe -X DELETE "http://localhost:8080/members/1"
 * 결과: 성공 시 deleted, 대상이 없으면 not found
 */