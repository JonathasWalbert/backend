package com.alanacloset.Alana.closet.infrastructure.entitys.Order.ItemOrder;

import com.alanacloset.Alana.closet.infrastructure.entitys.Order.Order;
import com.alanacloset.Alana.closet.infrastructure.entitys.Product.Product;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;

@Table(name="item_orders")
@Entity(name="item_order")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of="id")
public class ItemOrder {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @ManyToOne(optional = false)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;


    @NotNull
    @Min(1)
    private Integer quantity;


    @Transient
    public BigDecimal getValueTotalItemOrder()
    {
        BigDecimal priceUnit = product.getIsPromotional() != null && product.getIsPromotional() ? product.getPromotionalPrice() : product.getPrice();
        return priceUnit.multiply(BigDecimal.valueOf(quantity));
    }

}
