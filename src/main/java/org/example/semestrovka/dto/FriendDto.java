package org.example.semestrovka.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.semestrovka.models.Friendship;
import org.example.semestrovka.models.enam.FriendshipStatus;
import org.example.semestrovka.models.enam.FriendshipType;

import java.util.List;
import java.util.stream.Collectors;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FriendDto {
    private Long id;
    private UserDto user;
    private FriendshipStatus status;
    private FriendshipType type;

    public static FriendDto from(Friendship friendship) {
        UserDto userToShow = UserDto.from(friendship.getFriend());
        
        return FriendDto.builder()
                .id(friendship.getId())
                .user(userToShow)
                .status(friendship.getStatus())
                .type(friendship.getType())
                .build();
    }

    public static List<FriendDto> from(List<Friendship> friendships) {
        return friendships.stream()
                .map(FriendDto::from)
                .collect(Collectors.toList());
    }
}
