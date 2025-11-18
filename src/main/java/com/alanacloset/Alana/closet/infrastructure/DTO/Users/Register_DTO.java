package com.alanacloset.Alana.closet.infrastructure.DTO.Users;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record Register_DTO(
        @NotBlank
        String name,
        @NotBlank
        String lastname,
        @Email
        String email,
        @Size(min = 6, max = 16)
        String password
) {
}
