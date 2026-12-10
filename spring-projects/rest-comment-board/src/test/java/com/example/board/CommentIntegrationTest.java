package com.example.board;

import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.MediaType;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.assertj.core.api.Assertions.*;
import static org.hamcrest.Matchers.containsString;

@SpringBootTest @AutoConfigureMockMvc
class CommentIntegrationTest {
 @Autowired MockMvc mvc;
 @Autowired PostRepository posts;
 @Autowired CommentRepository comments;
 @Autowired CommentService service;
 Long postId;
 String url;
 @BeforeEach void setup() {
  comments.deleteAll(); posts.deleteAll();
  postId=posts.save(new Post("테스트 제목","작성자","게시글 내용")).getId();
  url="/api/posts/"+postId+"/comments";
 }
 @Test void commentCrud() throws Exception {
  mvc.perform(get(url)).andExpect(status().isOk()).andExpect(content().json("[]"));
  mvc.perform(post(url).with(csrf()).contentType(MediaType.APPLICATION_JSON).content("{\"author\":\"홍길동\",\"content\":\"새 댓글\"}"))
   .andExpect(status().isCreated()).andExpect(jsonPath("$.author").value("홍길동"))
   .andExpect(jsonPath("$.content").value("새 댓글")).andExpect(jsonPath("$.createdAt").exists());
  Long id=comments.findAll().getFirst().getId();
  mvc.perform(get(url)).andExpect(jsonPath("$.length()").value(1));
  mvc.perform(patch(url+"/"+id).with(csrf()).contentType(MediaType.APPLICATION_JSON).content("{\"content\":\"수정 내용\"}"))
   .andExpect(status().isOk()).andExpect(jsonPath("$.content").value("수정 내용"));
  assertThat(comments.findById(id).orElseThrow().getContent()).isEqualTo("수정 내용");
  mvc.perform(delete(url+"/"+id).with(csrf())).andExpect(status().isNoContent());
  assertThat(comments.count()).isZero();
 }
 @Test void sorting() throws Exception {
  service.create(postId,"a","첫 댓글"); service.create(postId,"b","두 번째 댓글");
  mvc.perform(get(url+"?sort=oldest")).andExpect(jsonPath("$[0].content").value("첫 댓글"));
  mvc.perform(get(url+"?sort=newest")).andExpect(jsonPath("$[0].content").value("두 번째 댓글"));
  mvc.perform(get(url+"?sort=unsafe")).andExpect(status().isBadRequest());
 }
 @Test void validationAndMalformedJson() throws Exception {
  mvc.perform(post(url).with(csrf()).contentType(MediaType.APPLICATION_JSON).content("{\"author\":\" \",\"content\":\" \"}"))
   .andExpect(status().isBadRequest()).andExpect(jsonPath("$.message").exists());
  mvc.perform(post(url).with(csrf()).contentType(MediaType.APPLICATION_JSON).content("{\"author\":\"a\",\"content\":\""+"x".repeat(1001)+"\"}"))
   .andExpect(status().isBadRequest());
  mvc.perform(post(url).with(csrf()).contentType(MediaType.APPLICATION_JSON).content("{\"author\":\""+"a".repeat(41)+"\",\"content\":\"ok\"}"))
   .andExpect(status().isBadRequest());
  mvc.perform(post(url).with(csrf()).contentType(MediaType.APPLICATION_JSON).content("broken"))
   .andExpect(status().isBadRequest()).andExpect(jsonPath("$.message").exists());
  assertThat(comments.count()).isZero();
 }
 @Test void missingAndCrossPostIsolation() throws Exception {
  Long id=service.create(postId,"a","내용").id();
  Long other=posts.save(new Post("다른 글","b","본문")).getId();
  mvc.perform(get("/api/posts/999999/comments")).andExpect(status().isNotFound());
  mvc.perform(post("/api/posts/999999/comments").with(csrf()).contentType(MediaType.APPLICATION_JSON).content("{\"author\":\"a\",\"content\":\"내용\"}"))
   .andExpect(status().isNotFound());
  mvc.perform(patch("/api/posts/"+other+"/comments/"+id).with(csrf()).contentType(MediaType.APPLICATION_JSON).content("{\"content\":\"공격\"}"))
   .andExpect(status().isNotFound());
  mvc.perform(delete("/api/posts/"+other+"/comments/"+id).with(csrf())).andExpect(status().isNotFound());
  assertThat(comments.findById(id).orElseThrow().getContent()).isEqualTo("내용");
 }
 @Test void csrfProtection() throws Exception {
  Long id=service.create(postId,"a","원본").id();
  mvc.perform(post(url).contentType(MediaType.APPLICATION_JSON).content("{\"author\":\"a\",\"content\":\"내용\"}"))
   .andExpect(status().isForbidden());
  mvc.perform(patch(url+"/"+id).contentType(MediaType.APPLICATION_JSON).content("{\"content\":\"변경\"}"))
   .andExpect(status().isForbidden());
  mvc.perform(delete(url+"/"+id)).andExpect(status().isForbidden());
  assertThat(comments.count()).isEqualTo(1);
 }
 @Test void pagesAndPostCreate() throws Exception {
  mvc.perform(get("/posts")).andExpect(status().isOk());
  mvc.perform(get("/posts/new")).andExpect(status().isOk());
  mvc.perform(get("/posts/"+postId)).andExpect(status().isOk())
   .andExpect(content().string(containsString("name=\"csrf-token\"")))
   .andExpect(content().string(containsString("/comments.js")));
  mvc.perform(get("/posts/999999")).andExpect(status().isNotFound());
  mvc.perform(post("/posts").with(csrf()).param("title","새 게시글").param("author","홍길동").param("content","본문"))
   .andExpect(status().is3xxRedirection());
  mvc.perform(post("/posts").with(csrf()).param("title"," ").param("author"," ").param("content"," "))
   .andExpect(status().isOk()).andExpect(model().attributeHasFieldErrors("form","title","author","content"));
  assertThat(posts.count()).isEqualTo(2);
 }
 @Test void updateValidationAndLengthBoundary() throws Exception {
  Long id=service.create(postId,"a","원본").id();
  mvc.perform(patch(url+"/"+id).with(csrf()).contentType(MediaType.APPLICATION_JSON).content("{\"content\":\"   \"}"))
   .andExpect(status().isBadRequest());
  mvc.perform(patch(url+"/"+id).with(csrf()).contentType(MediaType.APPLICATION_JSON).content("{\"content\":\""+"x".repeat(1000)+"\"}"))
   .andExpect(status().isOk());
  assertThat(comments.findById(id).orElseThrow().getContent()).hasSize(1000);
 }
}
