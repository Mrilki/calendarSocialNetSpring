package org.example.semestrovka.services.Impl;

import jakarta.transaction.Transactional;
import org.example.semestrovka.controllers.GlobalExceptionHandler;
import org.example.semestrovka.converters.HashtagConvertor;
import org.example.semestrovka.dto.PostDto;
import org.example.semestrovka.dto.PostForm;
import org.example.semestrovka.models.Hashtag;
import org.example.semestrovka.models.Image;
import org.example.semestrovka.models.Post;
import org.example.semestrovka.models.User;
import org.example.semestrovka.repository.PostRepository;
import org.example.semestrovka.repository.UserRepository;
import org.example.semestrovka.services.HashtagService;
import org.example.semestrovka.services.ImageService;
import org.example.semestrovka.services.PostService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class PostServiceImpl implements PostService {
    @Autowired
    private PostRepository postRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ImageService imageService;
    @Autowired
    private HashtagService hashtagService;
    @Autowired
    private HashtagConvertor hashtagConvertor;

    private static final Logger log = LoggerFactory.getLogger(PostServiceImpl.class);

    @Override
    @Transactional
    public Long addPost(PostForm postForm, String username) {
        try {
            Image image = null;
            if (postForm.getImage() != null && !postForm.getImage().isEmpty()) {
                try {
                    image = imageService.saveImage(postForm.getImage());
                } catch (Exception e) {
                    log.error("Ошибка сохранения изображения: {}", e.getMessage());
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Ошибка при сохранении изображения");
                }
            }

            User author = userRepository.findByUsername(username)
                    .orElseThrow(() -> {
                        log.error("Пользователь {} не найден", username);
                        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Пользователь " + username + " не найден");
                    });

            List<Hashtag> hashtags;
            try {
                hashtags = hashtagService.addHashtags(hashtagConvertor.parseHashtags(postForm.getHashtag()));
            } catch (Exception e) {
                log.error("Ошибка хештегов: {}", e.getMessage());
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Ошибка при обработке хештегов");
            }

            Post post = Post.builder()
                    .title(postForm.getTitle())
                    .content(postForm.getContent())
                    .author(author)
                    .postDate(postForm.getPostDate())
                    .image(image)
                    .hashtags(hashtags)
                    .visibility(postForm.getVisibility())
                    .spentAmount(postForm.getSpentAmount())
                    .build();

            try {
                postRepository.save(post);
                log.info("Создан пост {}", post.getId());
                return post.getId();
            } catch (IllegalArgumentException e) {
                log.error("Ошибка создания поста: {}", e.getMessage());
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Нельзя создать пост с такими параметрами");
            }
        } catch (ResponseStatusException e) {
            throw e;
        } catch (Exception e) {
            log.error("Ошибка: {}", e.getMessage());
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Ошибка при создании поста");
        }
    }

    @Override
    public List<PostDto> getAvailablePosts(String username) {
        try {
            User user = userRepository.findByUsername(username)
                    .orElseThrow(() -> {
                        log.error("Пользователь {} не найден", username);
                        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Пользователь " + username + " не найден");
                    });
            List<Post> posts = postRepository.findMainPagePosts(user, null);
            log.info("Получены посты для {}", username);
            return PostDto.from(posts);
        } catch (ResponseStatusException e) {
            throw e;
        } catch (Exception e) {
            log.error("Ошибка получения постов: {}", e.getMessage());
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Ошибка при получении постов");
        }
    }

    @Override
    public List<PostDto> getProfilePosts(Long profileUserId, String viewerUsername) {
        User profileUser = userRepository.findById(profileUserId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Пользователь c ID" + profileUserId + "не найден"));
        User viewer = userRepository.findByUsername(viewerUsername)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Пользователь " + viewerUsername + "не найден"));
        List<Post> posts = postRepository.findProfilePagePosts(profileUser, viewer, null);
        return PostDto.from(posts);
    }

    @Override
    public List<PostDto> getProfilePostsByHashtag(Long profileUserId, String viewerUsername, Long hashtagId) {
        User profileUser = userRepository.findById(profileUserId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Пользователь " + profileUserId + "не найден"));
        User viewer = userRepository.findByUsername(viewerUsername)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Пользователь " + viewerUsername + "не найден"));
        List<Post> posts = postRepository.findProfilePagePosts(profileUser, viewer, hashtagId);
        return PostDto.from(posts);
    }

    @Override
    public List<PostDto> getAvailablePostsByHashtag(String username, Long hashtagId) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Пользователь " + username + "не найден"));
        List<Post> posts = postRepository.findMainPagePosts(user, hashtagId);
        return PostDto.from(posts);
    }

    @Override
    public boolean postExist(Long id) {
        return postRepository.existsById(id);
    }

    @Override
    public PostDto getPostById(Long id) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Пост с ID " + id + "не найден"));
        return PostDto.from(post);
    }

    @Override
    @Transactional
    public void deletePost(Long postId, String username) {
        try {
            Post post = postRepository.findById(postId)
                    .orElseThrow(() -> {
                        log.error("Пост {} не найден", postId);
                        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Пост с ID " + postId + " не найден");
                    });

            if (!post.getAuthor().getUsername().equals(username)) {
                log.error("{} пытается удалить чужой пост {}", username, postId);
                throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Нельзя удалить чужой пост");
            }

            try {
                if (post.getImage() != null) {
                    imageService.deleteImage(post.getImage().getStorageFileName());
                }
                postRepository.delete(post);
                log.info("{} удалил пост {}", username, postId);
            } catch (Exception e) {
                log.error("Ошибка удаления поста {}: {}", postId, e.getMessage());
                throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Ошибка при удалении поста");
            }
        } catch (ResponseStatusException e) {
            throw e;
        } catch (Exception e) {
            log.error("Ошибка: {}", e.getMessage());
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Ошибка при удалении поста");
        }
    }

    @Override
    @Transactional
    public void updatePost(Long postId, PostForm postForm, String username) {
        try {
            Post post = postRepository.findById(postId)
                    .orElseThrow(() -> {
                        log.error("Пост {} не найден", postId);
                        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Пост с ID " + postId + " не найден");
                    });

            if (!post.getAuthor().getUsername().equals(username)) {
                log.error("{} пытается изменить чужой пост {}", username, postId);
                throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Нельзя обновлять чужой пост");
            }

            try {
                if (postForm.getImage() != null && !postForm.getImage().isEmpty()) {
                    Image newImage = imageService.saveImage(postForm.getImage());
                    Image oldImage = post.getImage();
                    post.setImage(newImage);

                    if (oldImage != null) {
                        imageService.deleteImage(oldImage.getStorageFileName());
                    }
                }

                List<Hashtag> hashtags = hashtagService.addHashtags(hashtagConvertor.parseHashtags(postForm.getHashtag()));
                post.setTitle(postForm.getTitle());
                post.setContent(postForm.getContent());
                post.setPostDate(postForm.getPostDate());
                post.setVisibility(postForm.getVisibility());
                post.setSpentAmount(postForm.getSpentAmount());
                post.setHashtags(hashtags);

                postRepository.save(post);
                log.info("{} обновил пост {}", username, postId);
            } catch (IllegalArgumentException e) {
                log.error("Ошибка обновления поста {}: {}", postId, e.getMessage());
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Нельзя обновить пост с такими параметрами");
            } catch (Exception e) {
                log.error("Ошибка обновления поста {}: {}", postId, e.getMessage());
                throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Ошибка при обновлении поста");
            }
        } catch (ResponseStatusException e) {
            throw e;
        } catch (Exception e) {
            log.error("Ошибка: {}", e.getMessage());
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Ошибка при обновлении поста");
        }
    }

    @Override
    public List<PostDto> getAllPosts() {
        try {
            List<Post> posts = postRepository.findAllByOrderByPostDateDesc();
            log.info("Получены все посты");
            return PostDto.from(posts);
        } catch (Exception e) {
            log.error("Ошибка получения постов: {}", e.getMessage());
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Ошибка при получении списка постов");
        }
    }
}
