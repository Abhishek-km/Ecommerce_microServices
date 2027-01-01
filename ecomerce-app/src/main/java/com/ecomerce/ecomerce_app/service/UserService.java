package com.ecomerce.ecomerce_app.service;

import com.ecomerce.ecomerce_app.dto.UserRequest;
import com.ecomerce.ecomerce_app.dto.UserResponse;
import com.ecomerce.ecomerce_app.model.User;
import com.ecomerce.ecomerce_app.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    private final ModelMapper modelMapper;

    public List<UserResponse> fetchAllUsers(){
        return userRepository.findAll().stream()
                .map(obj -> modelMapper.map(obj, UserResponse.class))
                .collect(Collectors.toList());
    }

    public void addUser(UserRequest user){
        userRepository.save(modelMapper.map(user, User.class));
    }

    public Optional<UserResponse> fetchUser(Long id) {
        Optional<User> existingUser = userRepository.findById(id);
        if (existingUser.isPresent())
            return Optional.ofNullable(modelMapper.map(existingUser, UserResponse.class));
        return null;
    }

    public boolean updateUser(Long id, UserRequest updatedUserReq) {
        User updatedUser = modelMapper.map(updatedUserReq, User.class);
        return userRepository.findById(id)
                .map(existingUser -> {
                    existingUser.setFirstName(updatedUser.getFirstName());
                    existingUser.setLastName(updatedUser.getLastName());
                    userRepository.save(existingUser);
                    return true;
                }).orElse(false);
    }
}
