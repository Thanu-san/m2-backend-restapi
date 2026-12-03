package kh.edu.istad.m2restapi.dto;

public record UserUpdateRequest(
        String name,
        Boolean isActive
) {
}
