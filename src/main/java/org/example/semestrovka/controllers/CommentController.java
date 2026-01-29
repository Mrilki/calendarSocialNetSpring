package org.example.semestrovka.controllers;

import org.example.semestrovka.dto.CommentDto;
import org.example.semestrovka.dto.CommentForm;
import org.example.semestrovka.services.CommentService;
import org.example.semestrovka.services.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/comments")
public class CommentController {
    @Autowired
    private CommentService commentService;
    @Autowired
    private PostService postService;


    @GetMapping("/post/{postId}")
    public ResponseEntity<List<CommentDto>> getCommentsByPostId(@PathVariable long postId) {
        List<CommentDto> comments = commentService.getCommentsByPostId(postId);
        return ResponseEntity.ok(comments);
    }
    @GetMapping("/{commentId}")
    public ResponseEntity<CommentDto> getCommentById(@PathVariable long commentId) {
        CommentDto comment = commentService.getCommentById(commentId);
        if (comment != null) {
            return ResponseEntity.ok(comment);
        }else {
            return ResponseEntity.notFound().build();
        }
    }
    @DeleteMapping("/{commentId}")
    public ResponseEntity<String> deleteComment(@PathVariable long commentId, Principal principal) {
        boolean isDeleted = commentService.deleteComment(commentId, principal.getName());
        if (isDeleted) {
            return ResponseEntity.ok().build();
        }else {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
    }
    @PutMapping("/{commentId}")
    public ResponseEntity<CommentDto> updateComment(@PathVariable long commentId,
                                                @RequestBody CommentForm commentForm,
                                                Principal principal) {
        CommentDto updated = commentService.updateComment(commentForm, commentId, principal.getName());

        if (updated != null) {
            return ResponseEntity.ok(updated);
        } else {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
    }
    @PostMapping("/{postId}")
    public ResponseEntity<CommentDto> createComment(@PathVariable long postId, @RequestBody CommentForm commentForm, Principal principal) {
        if (postService.postExist(postId)) {
            CommentDto commentDto = commentService.addComment(commentForm, postId, principal.getName());
            return ResponseEntity.status(HttpStatus.CREATED).body(commentDto);
        }else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}
