package com.api.redis.mapper;

import com.api.redis.dto.UserRequest;
import com.api.redis.dto.UserResponse;
import com.api.redis.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User toUserFromUserRequest(UserRequest userRequest) {
        return User.builder()
                .email(userRequest.email())
                .phone(userRequest.phone())
                .name(userRequest.name())
                .build();
    }

    public UserResponse toUserResponseFromUser(User user) {
        return UserResponse.builder()
                .userId(user.getUserId())
                .phone(user.getPhone())
                .name(user.getName())
                .email(user.getEmail())
                .build();
    }

}
