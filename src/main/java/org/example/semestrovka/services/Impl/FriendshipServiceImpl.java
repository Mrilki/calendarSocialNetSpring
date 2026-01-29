package org.example.semestrovka.services.Impl;

import org.example.semestrovka.dto.FriendDto;
import org.example.semestrovka.dto.FriendForm;
import org.example.semestrovka.models.Friendship;
import org.example.semestrovka.models.User;
import org.example.semestrovka.models.enam.FriendshipStatus;
import org.example.semestrovka.models.enam.FriendshipType;
import org.example.semestrovka.repository.FriendshipRepository;
import org.example.semestrovka.repository.UserRepository;
import org.example.semestrovka.services.FriendshipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FriendshipServiceImpl implements FriendshipService {

    @Autowired
    UserRepository userRepository;
    @Autowired
    FriendshipRepository friendshipRepository;

    @Override
    public void addFriendship(FriendForm friendForm, String username) {
        Optional<User> userOptional = userRepository.findByUsername(username);
        Optional<User> friendOptional = userRepository.findByUsername(friendForm.getUsername());
        if (friendOptional.isPresent() && userOptional.isPresent()) {
            User user = userOptional.get();
            User friend = friendOptional.get();

            if (user.getId().equals(friend.getId())) {
                return;
            }

            Optional<Friendship> existingFriendship = friendshipRepository.findByUserAndFriend(user, friend);
            Optional<Friendship> existingReverseFriendship = friendshipRepository.findByUserAndFriend(friend, user);

            if (existingFriendship.isPresent() || existingReverseFriendship.isPresent()) {
                return;
            }

            Friendship friendshipReceiver = Friendship.builder()
                    .user(friend)
                    .friend(user)
                    .status(FriendshipStatus.INCOMING)
                    .type(FriendshipType.FRIEND)
                    .build();
            friendshipRepository.save(friendshipReceiver);

            Friendship friendshipSender = Friendship.builder()
                    .user(user)
                    .friend(friend)
                    .status(FriendshipStatus.OUTGOING)
                    .type(FriendshipType.FRIEND)
                    .build();
            friendshipRepository.save(friendshipSender);
        }
    }

    @Override
    public void acceptFriendship(FriendForm friendForm, String username) {
        Optional<User> userOptional = userRepository.findByUsername(username);
        Optional<User> friendOptional = userRepository.findByUsername(friendForm.getUsername());
        if (friendOptional.isPresent() && userOptional.isPresent()) {
            User currentUser = userOptional.get();
            User requestSender = friendOptional.get();

            Optional<Friendship> incomingRequest = friendshipRepository.findByUserAndFriendAndStatus(
                    currentUser, requestSender, FriendshipStatus.INCOMING);

            Optional<Friendship> outgoingRequest = friendshipRepository.findByUserAndFriendAndStatus(
                    requestSender, currentUser, FriendshipStatus.OUTGOING);

            if (incomingRequest.isPresent() && outgoingRequest.isPresent()) {
                Friendship incoming = incomingRequest.get();
                Friendship outgoing = outgoingRequest.get();

                incoming.setStatus(FriendshipStatus.ACCEPTED);
                incoming.setType(FriendshipType.FRIEND);
                friendshipRepository.save(incoming);

                outgoing.setStatus(FriendshipStatus.ACCEPTED);
                outgoing.setType(FriendshipType.FRIEND);
                friendshipRepository.save(outgoing);
            }
        }
    }

    @Override
    public void rejectFriendship(FriendForm friendForm, String username) {
        Optional<User> userOptional = userRepository.findByUsername(username);
        Optional<User> friendOptional = userRepository.findByUsername(friendForm.getUsername());
        if (friendOptional.isPresent() && userOptional.isPresent()) {
            User currentUser = userOptional.get();
            User otherUser = friendOptional.get();

            List<Friendship> allFriendships = friendshipRepository.findAllByUserAndFriendOrFriendAndUser(
                    currentUser, otherUser, otherUser, currentUser);

            if (!allFriendships.isEmpty()) {
                friendshipRepository.deleteAll(allFriendships);
            }
        }
    }

    @Override
    public List<FriendDto> getPendingRequestsByUsername(String username) {
        Optional<User> userOptional = userRepository.findByUsername(username);
        if (userOptional.isPresent()) {
            User user = userOptional.get();
            List<Friendship> friendships = friendshipRepository.findByUserAndStatus(user, FriendshipStatus.INCOMING);

            return FriendDto.from(friendships);
        }
        return List.of();
    }

    @Override
    public List<FriendDto> getFriendsByUsername(String username) {
        Optional<User> userOptional = userRepository.findByUsername(username);
        if (userOptional.isPresent()) {
            User user = userOptional.get();
            List<Friendship> friendships = friendshipRepository.findByUserAndStatus(user, FriendshipStatus.ACCEPTED);

            return FriendDto.from(friendships);
        }
        return List.of();
    }

    @Override
    public void updateFriendshipType(FriendForm friendForm, String username, boolean isBestFriend) {
        Optional<User> userOptional = userRepository.findByUsername(username);
        Optional<User> friendOptional = userRepository.findByUsername(friendForm.getUsername());
        if (friendOptional.isPresent() && userOptional.isPresent()) {
            User currentUser = userOptional.get();
            User friend = friendOptional.get();

            Optional<Friendship> friendship = friendshipRepository.findByUserAndFriendAndStatus(
                    currentUser, friend, FriendshipStatus.ACCEPTED);

            if (friendship.isPresent()) {
                FriendshipType newType = isBestFriend ? FriendshipType.BEST_FRIEND : FriendshipType.FRIEND;

                Friendship currentFriendship = friendship.get();
                currentFriendship.setType(newType);

                friendshipRepository.save(currentFriendship);
            }
        }
    }

    @Override
    public Optional<FriendshipType> getFriendshipType(String currentUsername, String otherUsername) {
        Optional<User> currentUserOpt = userRepository.findByUsername(currentUsername);
        Optional<User> otherUserOpt = userRepository.findByUsername(otherUsername);

        if (currentUserOpt.isPresent() && otherUserOpt.isPresent()) {
            User currentUser = currentUserOpt.get();
            User otherUser = otherUserOpt.get();

            Optional<Friendship> friendship = friendshipRepository.findByUserAndFriendAndStatus(
                    currentUser, otherUser, FriendshipStatus.ACCEPTED);

            return friendship.map(Friendship::getType);
        }

        return Optional.empty();
    }
}
