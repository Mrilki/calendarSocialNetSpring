package org.example.semestrovka.repository;

import org.example.semestrovka.models.Post;
import org.example.semestrovka.models.User;
import org.example.semestrovka.models.enam.PostVisibility;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {
    List<Post> findAllByOrderByPostDateDesc();

    @Query("SELECT DISTINCT p FROM Post p LEFT JOIN p.hashtags h WHERE " +
           "(:hashtagId IS NULL OR h.id = :hashtagId) AND (" +
           "p.visibility = 'PUBLIC' OR " +
           "p.author = :viewer OR " +
           "(p.visibility = 'FRIENDS' AND EXISTS " +
           "    (SELECT f FROM Friendship f WHERE f.user = :viewer AND f.friend = p.author AND f.status = 'ACCEPTED')) OR " +
           "(p.visibility = 'BEST_FRIENDS' AND EXISTS " +
           "    (SELECT f FROM Friendship f WHERE f.user = :viewer AND f.friend = p.author AND f.status = 'ACCEPTED' AND f.type = 'BEST_FRIEND'))) " +
           "ORDER BY p.postDate DESC")
    List<Post> findMainPagePosts(
            @Param("viewer") User viewer,
            @Param("hashtagId") Long hashtagId
    );

    @Query("SELECT DISTINCT p FROM Post p LEFT JOIN p.hashtags h WHERE " +
           "p.author = :profileUser AND " +
           "(:hashtagId IS NULL OR h.id = :hashtagId) AND (" +
           "p.author = :viewer OR " +
           "p.visibility = 'PUBLIC' OR " +
           "(p.visibility = 'FRIENDS' AND EXISTS " +
           "    (SELECT f FROM Friendship f WHERE f.user = :viewer AND f.friend = :profileUser AND f.status = 'ACCEPTED')) OR " +
           "(p.visibility = 'BEST_FRIENDS' AND EXISTS " +
           "    (SELECT f FROM Friendship f WHERE f.user = :viewer AND f.friend = :profileUser AND f.status = 'ACCEPTED' AND f.type = 'BEST_FRIEND'))) " +
           "ORDER BY p.postDate DESC")
    List<Post> findProfilePagePosts(
            @Param("profileUser") User profileUser,
            @Param("viewer") User viewer,
            @Param("hashtagId") Long hashtagId
    );
}
