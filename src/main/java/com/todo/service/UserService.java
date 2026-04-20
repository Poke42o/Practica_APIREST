package com.todo.service;

import com.todo.dto.CreateUserDto;
import com.todo.dto.UserDto;
import com.todo.entity.User;
import com.todo.exception.NoDataFoundException;
import com.todo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    public List<UserDto> getAll() {
        return userRepository.findAll()
                .stream()
                .map(user -> modelMapper.map(user, UserDto.class))
                .collect(Collectors.toList());
    }

    public UserDto getById(UUID id) {
        var user = userRepository.findById(id)
                .orElseThrow(() -> new NoDataFoundException("the user does not exist with id: " + id));

        return modelMapper.map(user, UserDto.class);
    }

    public UserDto createUser(CreateUserDto createUserDto) {
        User user = modelMapper.map(createUserDto, User.class);
        user.setStatus(User.UserStatus.valueOf(createUserDto.getStatus()));
        User savedUser = userRepository.save(user);
        return modelMapper.map(savedUser, UserDto.class);
    }

    public UserDto updateUser(UUID id, CreateUserDto createUserDto) {
        return userRepository.findById(id)
                .map(user -> {
                    user.setName(createUserDto.getName());
                    user.setLastName(createUserDto.getLastName());
                    user.setEmail(createUserDto.getEmail());
                    user.setStatus(User.UserStatus.valueOf(createUserDto.getStatus()));
                    return userRepository.save(user);
                })
                .map(user -> modelMapper.map(user, UserDto.class))
                .orElseThrow(() -> new NoDataFoundException("the user does not exist with id: " + id));
    }

    public boolean deleteUser(UUID id) {
        if (id == null || !userRepository.existsById(id)) {
            throw new NoDataFoundException("the user does not exist with id: " + id + " to delete");
        }
        userRepository.deleteById(id);
        return true;
    }
}
