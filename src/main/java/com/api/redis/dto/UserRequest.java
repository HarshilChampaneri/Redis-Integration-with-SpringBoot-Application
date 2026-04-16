package com.api.redis.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Builder;

@Builder
public record UserRequest(

        @NotBlank(message = "Name cannot be left Blank")
        String name,

        @NotBlank(message = "Phone Number cannot be left Blank")
        @Size(min = 10, max = 10, message = "Please enter the valid phone number")
        String phone,

        @NotBlank(message = "Email cannot be left blank")
        @Email(message = "Please enter the valid email")
        String email

) {
}
