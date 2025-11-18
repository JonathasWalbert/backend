package com.alanacloset.Alana.closet.infrastructure.repository.Order;

import com.alanacloset.Alana.closet.infrastructure.entitys.Order.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {

}
