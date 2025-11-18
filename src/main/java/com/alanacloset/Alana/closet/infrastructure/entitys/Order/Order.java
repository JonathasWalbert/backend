package com.alanacloset.Alana.closet.infrastructure.entitys.Order;


import com.alanacloset.Alana.closet.infrastructure.entitys.Order.ItemOrder.ItemOrder;
import jakarta.persistence.*;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Table(name="orders")
@Entity(name="OrderEntity")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of="id")
public class Order {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "owner_name")
    private String ownerName;

    @Enumerated(EnumType.STRING)
    private StatusOrder status;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItemOrder> items = new ArrayList<>();

    @Transient
    public BigDecimal getTotal() {
        return items.stream()
                .map(ItemOrder::getValueTotalItemOrder)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }


}
