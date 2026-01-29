package org.example.semestrovka.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.semestrovka.converters.DateConverter;
import org.example.semestrovka.models.Comment;

import java.util.List;
import java.util.stream.Collectors;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CommentDto {
    private Long id;
    private String text;
    private String createdAt;
    private String author;
    private Long postId;

    public static CommentDto from(Comment comment, DateConverter formatter) {
        return CommentDto.builder()
                .id(comment.getId())
                .text(comment.getText())
                .createdAt(formatter.convert(comment.getCreatedAt()))
                .author(comment.getAuthor().getUsername())
                .postId(comment.getPost().getId())
                .build();
    }
    public static List<CommentDto> from(List<Comment> comments, DateConverter formatter) {
        return comments.stream()
                .map(comment -> from(comment, formatter))
                .collect(Collectors.toList());
    }

}
