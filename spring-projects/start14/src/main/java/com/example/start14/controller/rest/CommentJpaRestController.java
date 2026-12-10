package com.example.start14.controller.rest;

import com.example.start14.entity.CommentEntity;
import com.example.start14.service.CommentJpaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jpa/rest/comment")
public class CommentJpaRestController {

    @Autowired
    private CommentJpaService commentService;

    @GetMapping("/list")
    public List<CommentEntity> getList(@RequestParam long customerId){
        return commentService.getCommentsByCustomerId(customerId);
    }

    @GetMapping("{id}")
    public CommentEntity getOne(@PathVariable long id){
        return commentService.getCommentById(id);
    }

    @PostMapping
    public ResponseEntity<CommentEntity> create(@RequestBody CommentEntity comment){
        commentService.createComment(comment);
        return ResponseEntity.status(HttpStatus.CREATED).body(comment);
    }

    @PutMapping
    public ResponseEntity<Void> update(@RequestBody CommentEntity comment){
        commentService.updateComment(comment);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id){
        commentService.deleteComment(id);
        return ResponseEntity.noContent().build();
    }



}
