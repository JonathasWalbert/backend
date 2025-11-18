package com.alanacloset.Alana.closet.infrastructure.services.Order;

import com.alanacloset.Alana.closet.business.ValidadorHorarioDeFuncionamento;
import com.alanacloset.Alana.closet.infrastructure.DTO.Order.CreateOrder_DTO;
import com.alanacloset.Alana.closet.infrastructure.DTO.Order.ItemOrder.ItemOrder_DTO;
import com.alanacloset.Alana.closet.infrastructure.DTO.Order.Order_DTO;
import com.alanacloset.Alana.closet.infrastructure.entitys.Order.ItemOrder.ItemOrder;
import com.alanacloset.Alana.closet.infrastructure.entitys.Order.Order;
import com.alanacloset.Alana.closet.infrastructure.entitys.Order.StatusOrder;
import com.alanacloset.Alana.closet.infrastructure.entitys.Product.Product;
import com.alanacloset.Alana.closet.infrastructure.exception.ValidacaoException;
import com.alanacloset.Alana.closet.infrastructure.repository.Order.OrderRepository;
import com.alanacloset.Alana.closet.infrastructure.repository.Product.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Service
public class OrderService {

    @Autowired
    private  OrderRepository orderRepository;
    @Autowired
    private  ProductRepository productRepository;

    @Autowired
    private ValidadorHorarioDeFuncionamento validador;

    @Transactional
    public Order createOrder(CreateOrder_DTO data) {

        validador.validar();

        Order order = new Order();
        order.setCreatedAt(LocalDateTime.now());
        order.setStatus(StatusOrder.Pendente);
        order.setOwnerName(data.ownerName());

        List<ItemOrder> items = new ArrayList<>();
        for (ItemOrder_DTO itemDTO : data.items()){
            Product product = productRepository.findById(itemDTO.productId())
                    .orElseThrow(() -> new ValidacaoException("Produto nao encontrado com ID: " + itemDTO.productId()));

            ItemOrder item = new ItemOrder();
            item.setProduct(product);
            item.setOrder(order);
            item.setQuantity(itemDTO.quantity());

            items.add(item);
        }

        order.setItems(items);
        return orderRepository.save(order);
    }

    public Page<Order_DTO> getAllOrders(@PageableDefault(size = 10, sort = {"created_at"}, page=0) Pageable pageable){
        Page<Order> orders = orderRepository.findAll(pageable);

        return orders.map(Order_DTO::new);
    }

    public Order getOrderById(Long id) {
        var order = orderRepository.findById(id)
                .orElseThrow(() -> new ValidacaoException("Pedido nao encontrado"));
        return order;
    }

    @Transactional
    public Order updateStatus(Long id, StatusOrder status){
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ValidacaoException("Pedido nao encontrado"));
        order.setStatus(status);
        return orderRepository.save(order);

    }

    @Transactional
    public void cancelOrder(Long id) {
        if(!orderRepository.existsById(id)){
            throw new ValidacaoException("Pedido nao encontrado");
        }
        updateStatus(id, StatusOrder.Cancelado);
    }

}
