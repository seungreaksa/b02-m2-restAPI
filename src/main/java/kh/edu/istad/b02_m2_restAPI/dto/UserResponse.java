package kh.edu.istad.b02_m2_restAPI.dto;

import java.util.UUID;

public record UserResponse(
        UUID id,
        String name,
        String username,
        boolean isActive
) {
}