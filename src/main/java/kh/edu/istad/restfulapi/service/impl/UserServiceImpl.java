package kh.edu.istad.restfulapi.service.impl;

import kh.edu.istad.restfulapi.dto.UserCreateRequest;
import kh.edu.istad.restfulapi.dto.UserResponse;
import kh.edu.istad.restfulapi.dto.UserUpdateRequest;
import kh.edu.istad.restfulapi.mapper.UserMapper;
import kh.edu.istad.restfulapi.model.User;
import kh.edu.istad.restfulapi.repository.UserRepository;
import kh.edu.istad.restfulapi.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class    UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public UserResponse updateById(UUID id, UserUpdateRequest userUpdateRequest) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found"
                ));
//        if(userUpdateRequest.fullName() != null)) {
//            user.setFullName(userUpdateRequest.fullName());
//        }
//        if(userUpdateRequest.isActive() != null)) {
//            user.setIsActive(userUpdateRequest.isActive());
//        }
        log.info("Before mapping: {}", user);
        userMapper.MapUserUpdateRequestToUser(userUpdateRequest, user);
        log.info("After mapping: {}", user);

        userRepository.save(user);

        return null;
    }

    @Override
    public void deleteById(UUID id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found"
                ));
        userRepository.delete(user);
    }

    @Override
    public UserResponse create(UserCreateRequest userCreateRequest) {

        // Validate username
        // Style 1
        if (userRepository.existsByUsernameAndIsActiveTrue(userCreateRequest.username())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Username already exists!"
            );
        }
        // Style 2
//        userRepository.findByUsernameAndIsActiveTrue(userCreateRequest.username())
//                .ifPresent(user -> {
//                    throw new ResponseStatusException(
//                            HttpStatus.CONFLICT,
//                            "Username already exists!"
//                    );
//                });

        User user = userMapper.MapUserCreateRequestToUser(userCreateRequest);
        user.setIsActive(true);

        User savedUser = userRepository.save(user);
        log.info("After saving user: {}", user.getId()); // We use "@Slf4j" for log

        return userMapper.MapUserToUserResponse(savedUser);
    }

    @Override
    public List<UserResponse> getAll() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::MapUserToUserResponse)
                .toList();
    }

    @Override
    public UserResponse getById(UUID id) {
        return userRepository.findById(id)
                .map(userMapper::MapUserToUserResponse)
                .orElseThrow(()->new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found, Please try again!"
                ));
    }

}