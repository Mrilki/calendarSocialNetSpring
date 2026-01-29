package org.example.semestrovka.services.Impl;

import org.example.semestrovka.converters.DateConverter;
import org.example.semestrovka.dto.CommentDto;
import org.example.semestrovka.dto.CommentForm;
import org.example.semestrovka.models.Comment;
import org.example.semestrovka.models.Post;
import org.example.semestrovka.models.User;
import org.example.semestrovka.repository.CommentRepository;
import org.example.semestrovka.repository.PostRepository;
import org.example.semestrovka.repository.UserRepository;
import org.example.semestrovka.services.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class CommentServiceImpl implements CommentService {
    @Autowired
    private CommentRepository commentRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PostRepository postRepository;
    @Autowired
    DateConverter dateConverter;

    @Override
    public CommentDto addComment(CommentForm commentForm, Long postId, String username) {
        User author = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found"));
        Comment comment = Comment.builder()
                .text(commentForm.getText())
                .author(author)
                .post(post)
                .createdAt(LocalDateTime.now())
                .build();
        commentRepository.save(comment);
        return CommentDto.from(comment, dateConverter);
    }

    @Override
    public CommentDto updateComment(CommentForm commentForm, Long postId, String username) {
        Optional<Comment> commentOptional = commentRepository.findById(postId);
        if (commentOptional.isPresent() && commentOptional.get().getAuthor().getUsername().equals(username)) {
            Comment comment = commentOptional.get();
            comment.setText(commentForm.getText());
            return CommentDto.from(commentRepository.save(comment), dateConverter);
        }
        return null;

    }

    @Override
    public List<CommentDto> getCommentsByPostId(Long postId) {
        return CommentDto.from(commentRepository.findByPostIdOrderByCreatedAtDesc(postId), dateConverter);
    }

    @Override
    public CommentDto getCommentById(Long commentId) {
        Optional<Comment> comment = commentRepository.findById(commentId);
        if (comment.isPresent()) {
            return CommentDto.from(comment.get(), dateConverter);
        }else {
            return null;
        }

    }

    @Override
    public boolean deleteComment(Long commentId, String username) {
        Optional<Comment> comment = commentRepository.findById(commentId);
        if (comment.isPresent()) {
            if (comment.get().getAuthor().getUsername().equals(username)) {
                commentRepository.delete(comment.get());
                return true;
            }else {
                return false;
            }
        }return false;
    }
}
