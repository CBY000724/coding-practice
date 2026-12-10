package com.example.board;


import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name="comments",indexes=@Index(name="idx_comment_post",columnList="post_id"))
public class Comment {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="post_id",nullable=false) private Post post;
 @Column(nullable=false,length=40) private String author;
 @Column(nullable=false,length=1000) private String content;
 @Column(nullable=false,updatable=false) private LocalDateTime createdAt;
 @Column(nullable=false) private LocalDateTime updatedAt;
 protected Comment() {}
 public Comment(Post post,String author,String content) { this.post=post; this.author=author; this.content=content; }
 @PrePersist void init() { createdAt=updatedAt=LocalDateTime.now(); }
 public void edit(String content) { this.content=content; this.updatedAt=LocalDateTime.now(); }
 public Long getId() { return id; }
 public String getAuthor() { return author; }
 public String getContent() { return content; }
 public LocalDateTime getCreatedAt() { return createdAt; }
 public LocalDateTime getUpdatedAt() { return updatedAt; }
}
