package com.ecomerce.ecomerce_app.service;

import com.ecomerce.ecomerce_app.dto.AddressDTO;
import com.ecomerce.ecomerce_app.dto.UserRequest;
import com.ecomerce.ecomerce_app.dto.UserResponse;
import com.ecomerce.ecomerce_app.model.Address;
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

    // Insted of Model mapper we can also manually Map the DTO's to entity and vice versa
    private void updateUserFromRequest(User user, UserRequest userRequest) {
        user.setFirstName(userRequest.getFirstName());
        user.setLastName(userRequest.getLastName());
        user.setEmail(userRequest.getEmail());
        user.setPhone(userRequest.getPhone());
        if (userRequest.getAddress() != null) {
            Address address = new Address();
            address.setStreet(userRequest.getAddress().getStreet());
            address.setState(userRequest.getAddress().getState());
            address.setZipcode(userRequest.getAddress().getZipcode());
            address.setCity(userRequest.getAddress().getCity());
            address.setCountry(userRequest.getAddress().getCountry());
            user.setAddress(address);
        }
    }

    private UserResponse mapToUserResponse(User user){
        UserResponse response = new UserResponse();
        response.setId(String.valueOf(user.getId()));
        response.setFirstName(user.getFirstName());
        response.setLastName(user.getLastName());
        response.setEmail(user.getEmail());
        response.setPhone(user.getPhone());
        response.setRole(user.getRole());

        if (user.getAddress() != null) {
            AddressDTO addressDTO = new AddressDTO();
            addressDTO.setStreet(user.getAddress().getStreet());
            addressDTO.setCity(user.getAddress().getCity());
            addressDTO.setState(user.getAddress().getState());
            addressDTO.setCountry(user.getAddress().getCountry());
            addressDTO.setZipcode(user.getAddress().getZipcode());
            response.setAddress(addressDTO);
        }
        return response;
    }

}
