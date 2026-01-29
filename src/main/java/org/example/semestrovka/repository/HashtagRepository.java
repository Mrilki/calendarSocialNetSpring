package org.example.semestrovka.repository;

import org.example.semestrovka.models.Hashtag;
import org.example.semestrovka.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface HashtagRepository extends JpaRepository<Hashtag, Long> {
    Optional<Hashtag> findByName(String name);

    @Query("SELECT DISTINCT h FROM Hashtag h JOIN h.posts p WHERE p.author = :user ORDER BY h.name")
    List<Hashtag> findUserHashtags(@Param("user") User user);
}
