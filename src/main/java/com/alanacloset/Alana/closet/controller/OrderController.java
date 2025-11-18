package com.alanacloset.Alana.closet.controller;

import com.alanacloset.Alana.closet.infrastructure.DTO.Order.CreateOrder_DTO;
import com.alanacloset.Alana.closet.infrastructure.DTO.Order.OrderDetail_DTO;
import com.alanacloset.Alana.closet.infrastructure.DTO.Order.OrderUpdate_DTO;
import com.alanacloset.Alana.closet.infrastructure.DTO.Order.Order_DTO;
import com.alanacloset.Alana.closet.infrastructure.entitys.Order.Order;
import com.alanacloset.Alana.closet.infrastructure.services.Order.OrderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("pedidos")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping("todos")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity <Page<Order_DTO>> getAllOrders(Pageable pageable) {
        var pageOrders = orderService.getAllOrders(pageable);
        return ResponseEntity.ok(pageOrders);
    }

    @GetMapping("/{id}")
    public ResponseEntity <OrderDetail_DTO> getOrderById(@PathVariable Long id) {
        var order = orderService.getOrderById(id);
        return ResponseEntity.ok(new OrderDetail_DTO(order));
    }

    @PostMapping
    public ResponseEntity<Order_DTO> createOrder(@RequestBody @Valid CreateOrder_DTO data, UriComponentsBuilder uriBuilder){
        var order = orderService.createOrder(data);
        var uri = uriBuilder.path("/orders/{id}").buildAndExpand(order.getId()).toUri();

        return ResponseEntity.created(uri).body(new Order_DTO(order));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Order> updateStatus(@PathVariable Long id, @RequestBody @Valid OrderUpdate_DTO data){
        return ResponseEntity.ok(orderService.updateStatus(id, data.status()));
    }



    @DeleteMapping("/{id}")
    public ResponseEntity cancelOrder(@PathVariable Long id) {
        orderService.cancelOrder(id);
        return ResponseEntity.noContent().build();
    }
}
