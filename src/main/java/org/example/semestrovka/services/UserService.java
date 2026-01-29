package org.example.semestrovka.services;

import org.example.semestrovka.dto.UserDto;

public interface UserService {
    UserDto getUserById(Long id);
    UserDto getUserByUsername(String username);
}
