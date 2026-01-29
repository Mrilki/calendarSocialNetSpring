package org.example.semestrovka.services;

import org.example.semestrovka.models.Hashtag;

import java.util.List;

public interface HashtagService {
    List<Hashtag> addHashtags(List<String> hashtags);
    List<Hashtag> getUserHashtags(Long userId);
}
