package tech.project.inventory.graphql;

import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import org.springframework.graphql.data.method.annotation.*;
import org.springframework.stereotype.Controller;
import tech.project.inventory.dto.OrderDto;
import tech.project.inventory.service.OrderService;

import java.util.List;

@Controller
public class OrderGraphQLController {

    private final OrderService orderService;

    public OrderGraphQLController(OrderService orderService) {
        this.orderService = orderService;
    }

    @QueryMapping
    public List<OrderDto> allOrders() {
        return orderService.findAll();
    }

    @QueryMapping
    public OrderDto orderById(@Argument("id") Long id) {
        return orderService.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Order not found with id: " + id));
    }

    @QueryMapping
    public List<OrderDto> ordersByUser(@Argument("userId") Long userId) {
        return orderService.findByUserId(userId);
    }

    @QueryMapping
    public List<OrderDto> ordersByUserAndStatus(@Argument("userId") Long userId, @Argument("status") String status) {
        return orderService.findByUserIdAndStatus(userId, status);
    }

    @MutationMapping
    public OrderDto createOrder(@Valid @Argument("input") OrderDto input) {
        return orderService.create(input);
    }

    @MutationMapping
    public boolean deleteOrder(@Argument("id") Long id) {
        return orderService.deleteById(id);
    }
}