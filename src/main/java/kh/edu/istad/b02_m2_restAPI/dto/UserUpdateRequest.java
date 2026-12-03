package kh.edu.istad.b02_m2_restAPI.dto;

public record UserUpdateRequest(
        String name,
        String username,
        Boolean isActive
) {
}