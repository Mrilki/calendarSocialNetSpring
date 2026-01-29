package org.example.semestrovka.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.semestrovka.models.enam.PostVisibility;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PostForm {
    private String title;
    private String content;
    private LocalDate postDate;
    private MultipartFile image;
    private String hashtag;
    private PostVisibility visibility = PostVisibility.PUBLIC;
    private Double spentAmount;
}
