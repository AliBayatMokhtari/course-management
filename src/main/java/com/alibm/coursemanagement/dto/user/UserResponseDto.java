package com.alibm.coursemanagement.dto.user;

import com.alibm.coursemanagement.model.UserRole;

import java.util.UUID;

public record UserResponseDto(
        UUID id,
        String email,
        String firstName,
        String lastName,
        UserRole role
) {
}
