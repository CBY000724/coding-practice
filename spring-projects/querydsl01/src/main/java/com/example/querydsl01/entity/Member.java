package com.example.querydsl01.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;


import java.time.LocalDateTime;


@Entity
@Getter @Setter
@NoArgsConstructor
public class Member {


    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String name;
    private int age;
    private Double height;


    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime birthday;


    public Member(String name, int age) {
        this.name = name;
        this.age = age;
    }


    public Member(String name, int age, Double height, LocalDateTime birthday) {
        this.name = name;
        this.age = age;
        this.height = height;
        this.birthday = birthday;
    }


    public void update(String name, int age, Double height, LocalDateTime birthday) {
        this.name = name;
        this.age = age;
        this.height = height;
        this.birthday = birthday;
    }
}
