package com.example.start15.controller;

import com.example.start15.entity.CustomerEntity;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/jpa/rest")
public class ReturnExampleController {

    //단순 메시지
    @GetMapping("/string")
    public String returnString(){
        return "hello world 처리 완료";
    }

    // 객체를 리턴하면 Object->Json
    @GetMapping("/one")
    public CustomerEntity getOne(){
        CustomerEntity customer = new CustomerEntity();
        customer.setCustomerId(1L);
        customer.setName("홍길동");
        customer.setAge(25);
        customer.setHeight(180.5);
        customer.setBirthday(LocalDateTime.now());
        return customer;
    }

    @GetMapping("/list")
    public List<CustomerEntity> getList(){
        List<CustomerEntity> list = new ArrayList<>();

        CustomerEntity c1 = new CustomerEntity();
        c1.setCustomerId(1L);
        c1.setName("김철수");

        CustomerEntity c2 = new CustomerEntity();
        c2.setCustomerId(2L);
        c2.setName("이영희");

        list.add(c1);
        list.add(c2);
        return list;
    }

    @GetMapping("/map")
    public Map<String, Object> getMap(){
        Map<String, Object> response = new HashMap<>();

        CustomerEntity customer = new CustomerEntity();
        customer.setName("박지성");

        response.put("result", "success");
        response.put("data", customer);
        response.put("serverTime", LocalDateTime.now());

        return response;
    }

    // 5. ResponseEntity 활용 (Status + Object)
    //http://localhost:8090/jpa/rest/entity
    @GetMapping("/entity")
    public ResponseEntity<CustomerEntity> getEntity() {
        CustomerEntity entity = new CustomerEntity();
        entity.setCustomerId(100L);
        entity.setName("손흥민");
//        200	OK	요청이 성공적으로 처리됨. (가장 많이 사용)
//        201	CREATED	요청이 성공하여 새로운 리소스가 생성됨. (POST 요청 시 권장)
//        202	ACCEPTED	요청은 접수되었으나 처리가 아직 완료되지 않음. (배치 작업 등)
//        204	NO_CONTENT	요청은 성공했으나 응답 본문에 보낼 데이터가 없음. (주로 DELETE)
        return ResponseEntity.status(HttpStatus.CREATED).body(entity);
    }

    // 1. ResponseEntity<Void>: 데이터 없이 성공 상태만 알림 (204 No Content)
    //http://localhost:8090/jpa/rest/status/delete/user123
    @GetMapping("/status/delete/{id}")
    public ResponseEntity<Void> returnVoid(@PathVariable String id) {
        // 삭제 로직 실행...
        System.out.println("삭제 요청 ID: " + id);
        return ResponseEntity.noContent().build();
    }

    // 2. ResponseEntity<T>: 데이터와 커스텀 상태 코드 함께 전달 (201 Created)
    //http://localhost:8090/jpa/rest/status/create?name=kim
    @GetMapping("/status/create")
    public ResponseEntity<CustomerEntity> returnCreated(CustomerEntity entity) {
        // 저장 로직 실행...
        System.out.println("생성 요청 데이터: " + entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(entity);
    }

    // 3. Boolean: 단순 논리 결과 전달
    //http://localhost:8090/jpa/rest/status/check-id?id=admin
    @GetMapping("/status/check-id")
    public boolean isIdAvailable(@RequestParam String id) {
        return !"admin".equals(id); // admin이 아니면 사용 가능
    }

    // 1. Resource: 서버의 파일을 다운로드하도록 전송
    //http://localhost:8090/jpa/rest/file/download
    @GetMapping("/file/download")
    public ResponseEntity<Resource> downloadFile() {
        Resource resource = new ClassPathResource("static/a.jpg");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"a.jpg\"")
                .body(resource);
    }

    // 2. byte[]: 이미지 바이너리 데이터를 직접 전송
    //html image의 링크로 사용할 수 있다.
    //http://localhost:8090/jpa/rest/file/image
    @GetMapping(value = "/file/image", produces = MediaType.IMAGE_JPEG_VALUE)
    public byte[] returnImage() throws IOException {
        InputStream in = getClass().getResourceAsStream("/static/a.jpg");
        if (in == null) {
            throw new IOException("Image not found");
        }
        return in.readAllBytes();
    }
}
