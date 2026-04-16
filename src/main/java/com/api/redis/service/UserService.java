package com.api.redis.service;

import com.api.redis.dto.UserRequest;
import com.api.redis.dto.UserResponse;
import com.api.redis.entity.User;
import com.api.redis.mapper.UserMapper;
import com.api.redis.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Caching(
            evict = { @CacheEvict(value = "allUsers", allEntries = true) },
            put = { @CachePut(value = "users", key = "#result.userId()") }
    )
    public UserResponse createUser(UserRequest user) {
        log.info("Creating user and saving to DB");
        User finaluser = userMapper.toUserFromUserRequest(user);
        finaluser = userRepository.save(finaluser);
        return userMapper.toUserResponseFromUser(finaluser);
    }

    @Cacheable(value = "users", key = "#userId")
    public UserResponse getUserById(Long userId) throws Exception {
        log.info("CACHE MISS - FETCHING USER {} FORM DATABASE", userId);
        User user = userRepository.findById(userId).orElseThrow(
                () -> new Exception("User not Found")
        );
        return userMapper.toUserResponseFromUser(user);
    }

    @Cacheable(value = "allUsers", key = "'ALL'")
    public List<UserResponse> getAllUsers() throws Exception {
        log.info("CACHE MISS - FETCHING ALL USERS FROM DATABASE");
        List<User> users = userRepository.findAll();
        if (users.isEmpty()) {
            throw new Exception("No Users Found");
        }
        return users.stream()
                .map(userMapper::toUserResponseFromUser)
                .toList();
    }

    @Caching(evict = {
            @CacheEvict(value = "users", key = "#userId"),
            @CacheEvict(value = "allUsers", allEntries = true)
    })
    public String deleteUserById(Long userId) throws Exception {
        log.info("Deleting user {} and evicting from cache", userId);
        User user = userRepository.findById(userId).orElseThrow(
                () -> new Exception("User not Found")
        );
        userRepository.delete(user);
        return "User Deleted Successfully.";
    }
}
