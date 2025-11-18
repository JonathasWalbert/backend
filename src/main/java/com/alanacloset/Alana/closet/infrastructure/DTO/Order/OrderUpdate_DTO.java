package com.alanacloset.Alana.closet.infrastructure.DTO.Order;

import com.alanacloset.Alana.closet.infrastructure.entitys.Order.StatusOrder;
import jakarta.validation.constraints.NotNull;

public record OrderUpdate_DTO(

        @NotNull
        StatusOrder status
) {
}
