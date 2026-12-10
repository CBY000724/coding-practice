package com.example.start14.service;

import com.example.start14.entity.CommentEntity;
import com.example.start14.repository.CommentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class CommentJpaService {

    @Autowired
    private CommentRepository commentRepository;

    @Transactional(readOnly = true)
    public List<CommentEntity> getCommentsByCustomerId(long customerId) {
        List<CommentEntity> allComments = commentRepository.findAll();
        return allComments.stream()
                .filter(comment -> comment.getCustomerId() != null && comment.getCustomerId().equals(customerId))
                .collect(Collectors.toList());
    }

    public CommentEntity getCommentById(long commentId) {
        return commentRepository.findById(commentId).orElse(null);
    }

    public void createComment(CommentEntity comment) {
        if (comment.getWriteTime() == null){
            comment.setWriteTime(LocalDateTime.now());
        }
        commentRepository.save(comment);
    }

    public void updateComment(CommentEntity comment) {
        if (comment.getWriteTime() == null){
            comment.setWriteTime(LocalDateTime.now());
        }
        commentRepository.save(comment);
    }

    public void deleteComment(long commentId) {
        commentRepository.deleteById(commentId);
    }
}
