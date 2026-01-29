package org.example.semestrovka.repository;

import org.example.semestrovka.models.Friendship;
import org.example.semestrovka.models.User;
import org.example.semestrovka.models.enam.FriendshipStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface FriendshipRepository extends JpaRepository<Friendship, Long> {
    Optional<Friendship> findByUserAndFriend(User user, User friend);
    List<Friendship> findByUserAndStatus(User user, FriendshipStatus status);
    Optional<Friendship> findByUserAndFriendAndStatus(User user, User friend, FriendshipStatus status);

    @Query("SELECT f FROM Friendship f WHERE (f.user = :user1 AND f.friend = :friend1) OR (f.user = :user2 AND f.friend = :friend2)")
    List<Friendship> findAllByUserAndFriendOrFriendAndUser(
            @Param("user1") User user1, 
            @Param("friend1") User friend1,
            @Param("user2") User user2, 
            @Param("friend2") User friend2
    );
}
