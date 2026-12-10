package com.example.board;


import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name="posts")
public class Post {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,length=200) private String title;
 @Column(nullable=false,length=40) private String author;
 @Column(nullable=false,length=10000) private String content;
 @Column(nullable=false,updatable=false) private LocalDateTime createdAt;
 protected Post() {}
 public Post(String title,String author,String content) { this.title=title; this.author=author; this.content=content; }
 @PrePersist void init() { createdAt=LocalDateTime.now(); }
 public Long getId() { return id; }
 public String getTitle() { return title; }
 public String getAuthor() { return author; }
 public String getContent() { return content; }
 public LocalDateTime getCreatedAt() { return createdAt; }
}
