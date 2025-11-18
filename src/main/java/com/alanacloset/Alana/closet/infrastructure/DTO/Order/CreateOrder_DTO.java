package com.alanacloset.Alana.closet.infrastructure.DTO.Order;

import com.alanacloset.Alana.closet.infrastructure.DTO.Order.ItemOrder.ItemOrder_DTO;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record CreateOrder_DTO(
        @NotBlank
        String ownerName,

        @NotNull
        List<ItemOrder_DTO> items

) {
}
