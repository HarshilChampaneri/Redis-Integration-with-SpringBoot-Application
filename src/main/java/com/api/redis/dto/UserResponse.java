package com.api.redis.dto;

import lombok.Builder;

@Builder
public record UserResponse(
         Long userId,
         String name,
         String phone,
         String email
) {
}
