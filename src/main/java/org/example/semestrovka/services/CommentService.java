package org.example.semestrovka.services;


import org.example.semestrovka.dto.CommentDto;
import org.example.semestrovka.dto.CommentForm;

import java.util.List;

public interface CommentService {
    CommentDto addComment(CommentForm commentForm, Long postId, String username);
    CommentDto updateComment(CommentForm commentForm, Long postId, String username);
    List<CommentDto> getCommentsByPostId(Long postId);
    CommentDto getCommentById(Long commentId);
    boolean deleteComment(Long commentId, String username);

}
