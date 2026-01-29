package org.example.semestrovka.services.Impl;

import org.example.semestrovka.dto.UserDto;
import org.example.semestrovka.repository.UserRepository;
import org.example.semestrovka.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class UserServiceImpl implements UserService {

    private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDto getUserById(Long id) {
        try {
            return userRepository.findById(id)
                    .map(user -> {
                        log.info("Пользователь с ID {} успешно найден", id);
                        return UserDto.from(user);
                    })
                    .orElseThrow(() -> {
                        log.error("Пользователь с ID {} не найден", id);
                        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Пользователь с ID " + id + " не найден");
                    });
        } catch (Exception e) {
            log.error("Ошибка при поиске пользователя с ID {}: {}", id, e.getMessage());
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Ошибка при поиске пользователя");
        }
    }

    @Override
    public UserDto getUserByUsername(String username) {
        try {
            return userRepository.findByUsername(username)
                    .map(user -> {
                        log.info("Пользователь {} успешно найден", username);
                        return UserDto.from(user);
                    })
                    .orElseThrow(() -> {
                        log.error("Пользователь {} не найден", username);
                        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Пользователь " + username + " не найден");
                    });
        } catch (Exception e) {
            log.error("Ошибка при поиске пользователя {}: {}", username, e.getMessage());
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Ошибка при поиске пользователя");
        }
    }
}
