package com.example.board;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Sort;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.time.LocalDateTime;
import java.util.List;
@Service @Transactional(readOnly=true)
public class CommentService {
 private final PostRepository posts; private final CommentRepository comments;
 public CommentService(PostRepository posts,CommentRepository comments) { this.posts=posts; this.comments=comments; }
 public record View(Long id,String author,String content,LocalDateTime createdAt,LocalDateTime updatedAt) {
  static View from(Comment c) { return new View(c.getId(),c.getAuthor(),c.getContent(),c.getCreatedAt(),c.getUpdatedAt()); }
 }
 private Post post(Long id) { return posts.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"게시글이 없습니다.")); }
 private Comment comment(Long postId,Long id) { return comments.findByIdAndPostId(id,postId).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"댓글이 없습니다.")); }
 public List<View> list(Long postId,boolean newest) {
  post(postId);
  return comments.findByPostId(postId,Sort.by(newest?Sort.Direction.DESC:Sort.Direction.ASC,"id")).stream().map(View::from).toList();
 }
 @Transactional public View create(Long postId,String author,String content) {
  return View.from(comments.saveAndFlush(new Comment(post(postId),author.strip(),content.strip())));
 }
 @Transactional public View update(Long postId,Long id,String content) {
  Comment c=comment(postId,id); c.edit(content.strip()); return View.from(c);
 }
 @Transactional public void delete(Long postId,Long id) { comments.delete(comment(postId,id)); }
}
