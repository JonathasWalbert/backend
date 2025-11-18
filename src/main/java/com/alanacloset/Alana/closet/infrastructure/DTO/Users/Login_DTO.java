package com.alanacloset.Alana.closet.infrastructure.DTO.Users;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record Login_DTO(
        @Email
        String email,
        @NotBlank
        String password
) {
}
