package org.example.semestrovka.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.semestrovka.models.Hashtag;
import org.example.semestrovka.models.Image;
import org.example.semestrovka.models.Post;
import org.example.semestrovka.models.User;
import org.example.semestrovka.models.enam.PostVisibility;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PostDto {
    private Long id;
    private String title;
    private String content;
    private LocalDate date;
    private User author;
    private Image image;
    private List<Hashtag> hashtags;
    private PostVisibility visibility;
    private Double spentAmount;

    public static PostDto from(Post post) {
        return PostDto.builder()
                .author(post.getAuthor())
                .hashtags(post.getHashtags())
                .image(post.getImage())
                .title(post.getTitle())
                .content(post.getContent())
                .date(post.getPostDate())
                .id(post.getId())
                .visibility(post.getVisibility())
                .spentAmount(post.getSpentAmount())
                .build();
    }
    
    public static List<PostDto> from(List<Post> posts) {
        return posts.stream()
                .map(PostDto::from)
                .collect(Collectors.toList());
    }
}
