package org.example.semestrovka.services.Impl;

import org.example.semestrovka.dto.UserForm;
import org.example.semestrovka.models.User;
import org.example.semestrovka.models.enam.Role;
import org.example.semestrovka.repository.UserRepository;
import org.example.semestrovka.services.SignUpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class SignUpServiceImpl implements SignUpService {
    private static final Logger log = LoggerFactory.getLogger(SignUpServiceImpl.class);

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void addUser(UserForm userForm) {
        try {
            if (userRepository.findByUsername(userForm.getUsername()).isPresent()) {
                log.error("Имя {} занято", userForm.getUsername());
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Пользователь с таким именем уже существует");
            }

            User user = User.builder()
                    .firstName(userForm.getFirstName())
                    .lastName(userForm.getLastName())
                    .username(userForm.getUsername())
                    .password(passwordEncoder.encode(userForm.getPassword()))
                    .email(userForm.getEmail())
                    .role(Role.USER)
                    .build();

            try {
                userRepository.save(user);
                log.info("Зарегистрирован {}", user.getUsername());
            } catch (Exception e) {
                log.error("Ошибка регистрации {}: {}", user.getUsername(), e.getMessage());
                throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Ошибка при регистрации пользователя");
            }
        } catch (ResponseStatusException e) {
            throw e;
        } catch (Exception e) {
            log.error("Ошибка: {}", e.getMessage());
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Ошибка при регистрации пользователя");
        }
    }
}
