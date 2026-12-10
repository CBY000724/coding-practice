package com.example.board;


import org.springframework.context.annotation.*;
import org.springframework.boot.CommandLineRunner;
@Configuration
public class SampleData {
 @Bean CommandLineRunner sample(PostRepository posts,CommentRepository comments) {
  return args->{ if(posts.count()==0) {
   Post p=posts.save(new Post("REST API로 댓글을 추가해 보세요","foxman12","게시판 내용입니다.\n아래에서 화면 새로고침 없이 댓글을 등록하고 수정·삭제할 수 있습니다."));
   comments.save(new Comment(p,"foxman12","REST API를 이용한 댓글 추가"));
   comments.save(new Comment(p,"foxman12","하나 더 댓글 추가"));
  }};
 }
}
