package com.example.board;


import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import org.springframework.web.server.ResponseStatusException;
import java.net.URI;
import java.util.List;
@RestController @RequestMapping("/api/posts/{postId}/comments")
public class CommentApiController {
 private final CommentService service;
 public CommentApiController(CommentService service) { this.service=service; }
 public record CreateRequest(
  @NotBlank(message="작성자를 입력하세요.") @Size(max=40,message="작성자는 40자 이하입니다.") String author,
  @NotBlank(message="댓글을 입력하세요.") @Size(max=1000,message="댓글은 1000자 이하입니다.") String content) {}
 public record UpdateRequest(@NotBlank(message="댓글을 입력하세요.") @Size(max=1000,message="댓글은 1000자 이하입니다.") String content) {}
 @GetMapping public List<CommentService.View> list(@PathVariable Long postId,@RequestParam(defaultValue="oldest") String sort) {
  if (!sort.equals("oldest") && !sort.equals("newest")) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"정렬값이 올바르지 않습니다.");
  return service.list(postId,sort.equals("newest"));
 }
 @PostMapping public ResponseEntity<CommentService.View> create(@PathVariable Long postId,@Valid @RequestBody CreateRequest body) {
  var created=service.create(postId,body.author(),body.content());
  return ResponseEntity.created(URI.create("/api/posts/"+postId+"/comments/"+created.id())).body(created);
 }
 @PatchMapping("/{id}") public CommentService.View update(@PathVariable Long postId,@PathVariable Long id,@Valid @RequestBody UpdateRequest body) {
  return service.update(postId,id,body.content());
 }
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
 public void delete(@PathVariable Long postId,@PathVariable Long id) { service.delete(postId,id); }
}
