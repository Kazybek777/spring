package org.example.task1.service;

import org.example.task1.dto.UserDto;

import java.util.List;

public interface UserService {

    UserDto create(UserDto userDto);

    List<UserDto> getAll();

    UserDto getById(Long id);

    void delete(Long id);
}
