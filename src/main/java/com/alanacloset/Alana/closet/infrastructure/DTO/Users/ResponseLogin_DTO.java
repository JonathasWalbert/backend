package com.alanacloset.Alana.closet.infrastructure.DTO.Users;

import com.alanacloset.Alana.closet.infrastructure.entitys.Users.Users;
import jakarta.validation.Valid;

public record ResponseLogin_DTO(
        String token,
        @Valid UserResponse_DTO userResponse
) {
}
