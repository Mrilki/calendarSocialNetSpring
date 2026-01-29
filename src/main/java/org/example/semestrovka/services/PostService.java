package org.example.semestrovka.services;

import org.example.semestrovka.dto.PostDto;
import org.example.semestrovka.dto.PostForm;

import java.util.List;

public interface PostService {
    Long addPost(PostForm postForm, String username);
    List<PostDto> getAllPosts();
    List<PostDto> getAvailablePosts(String username);
    List<PostDto> getProfilePosts(Long profileUserId, String viewerUsername);
    List<PostDto> getProfilePostsByHashtag(Long profileUserId, String viewerUsername, Long hashtagId);
    List<PostDto> getAvailablePostsByHashtag(String username, Long hashtagId);
    PostDto getPostById(Long id);
    boolean postExist(Long id);
    void deletePost(Long postId, String username);
    void updatePost(Long postId, PostForm postForm, String username);
}
