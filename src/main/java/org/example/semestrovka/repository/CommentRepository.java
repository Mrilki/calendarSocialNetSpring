package org.example.semestrovka.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.example.semestrovka.models.Comment;

import java.util.List;


public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByPostIdOrderByCreatedAtDesc(Long postId);

}
