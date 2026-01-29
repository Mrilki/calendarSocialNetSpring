package org.example.semestrovka.services.Impl;

import org.example.semestrovka.models.Hashtag;
import org.example.semestrovka.models.User;
import org.example.semestrovka.repository.HashtagRepository;
import org.example.semestrovka.repository.UserRepository;
import org.example.semestrovka.services.HashtagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class HashtagServiceImpl implements HashtagService {
    @Autowired
    HashtagRepository hashtagRepository;
    
    @Autowired
    UserRepository userRepository;

    @Override
    public List<Hashtag> addHashtags(List<String> hashtagsName) {
        List<Hashtag> hashtagList = new ArrayList<>();
        for (String name : hashtagsName) {
            if (name == null || name.trim().isEmpty()) continue;
            name = name.toLowerCase();

            Optional<Hashtag> hashtag = hashtagRepository.findByName(name);
            if (hashtag.isPresent()) {
                hashtagList.add(hashtag.get());
            }else {
                hashtagList.add(hashtagRepository.save(Hashtag.builder().name(name).build()));
            }
        }
        return hashtagList;
    }

    @Override
    public List<Hashtag> getUserHashtags(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return hashtagRepository.findUserHashtags(user);
    }
}
