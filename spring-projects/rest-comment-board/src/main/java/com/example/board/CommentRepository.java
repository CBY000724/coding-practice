package com.example.board;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Sort;
import java.util.*;
public interface CommentRepository extends JpaRepository<Comment,Long> {
 List<Comment> findByPostId(Long postId,Sort sort);
 Optional<Comment> findByIdAndPostId(Long id,Long postId);
}
