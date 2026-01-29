package org.example.semestrovka.services;

import org.example.semestrovka.dto.FriendDto;
import org.example.semestrovka.dto.FriendForm;
import org.example.semestrovka.models.enam.FriendshipType;

import java.util.List;
import java.util.Optional;

public interface FriendshipService {
    void addFriendship(FriendForm friendForm, String username);
    void acceptFriendship(FriendForm friendForm, String username);
    void rejectFriendship(FriendForm friendForm, String username);
    List<FriendDto> getFriendsByUsername(String username);
    List<FriendDto> getPendingRequestsByUsername(String username);
    void updateFriendshipType(FriendForm friendForm, String username, boolean isBestFriend);
    Optional<FriendshipType> getFriendshipType(String currentUsername, String otherUsername);
}
