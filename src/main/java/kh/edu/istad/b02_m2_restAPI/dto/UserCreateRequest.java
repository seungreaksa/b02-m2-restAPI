package kh.edu.istad.b02_m2_restAPI.dto;

public record UserCreateRequest(
        String username,
        String password,
        String name
) {
}