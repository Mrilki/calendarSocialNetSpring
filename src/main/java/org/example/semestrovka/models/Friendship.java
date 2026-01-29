package org.example.semestrovka.models;

import jakarta.persistence.*;
import lombok.*;
import org.example.semestrovka.models.enam.FriendshipStatus;
import org.example.semestrovka.models.enam.FriendshipType;

@Entity
@Table(name = "friendships")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Friendship {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "friend_id", nullable = false)
    private User friend;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private FriendshipStatus status;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private FriendshipType type;
}