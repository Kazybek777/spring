package org.example.task1.service.impl;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.example.task1.dto.UserDto;
import org.example.task1.entity.User;
import org.example.task1.mapper.UserMapper;
import org.example.task1.repository.UserRepository;
import org.example.task1.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Service
public class UserServiceImpl implements UserService {

    UserRepository repository;
    UserMapper mapper;

    @Override
    public UserDto create(UserDto userDto) {
        User user = mapper.toEntity(userDto);
        User savedUser = repository.save(user);
        return mapper.toDto(savedUser);
    }

    @Override
    public List<UserDto> getAll() {
        List<User> users = repository.findAll();
        return mapper.toDtoList(users);
    }

    @Override
    public UserDto getById(Long id) {
        User user = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return mapper.toDto(user);
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("User not found");
        }
        repository.deleteById(id);
    }
}
