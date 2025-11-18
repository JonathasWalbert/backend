package com.alanacloset.Alana.closet.infrastructure.DTO.Users;

public record UserResponse_DTO(
        Long id,
        String name,
        String lastname,
        String email,
        String role
) {
}
