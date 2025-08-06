package tech.project.inventory.service;

import org.springframework.stereotype.Service;
import tech.project.inventory.dto.OrderDto;
import tech.project.inventory.mapper.OrderMapper;
import tech.project.inventory.model.Item;
import tech.project.inventory.model.Order;
import tech.project.inventory.model.User;
import tech.project.inventory.repository.ItemRepository;
import tech.project.inventory.repository.OrderRepository;
import tech.project.inventory.repository.UserRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;
    private final ItemRepository itemRepository;
    private final UserRepository userRepository;

    public OrderService(OrderRepository orderRepository, OrderMapper orderMapper,
                        ItemRepository itemRepository, UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.orderMapper = orderMapper;
        this.itemRepository = itemRepository;
        this.userRepository = userRepository;
    }

    public OrderDto create(OrderDto dto) {
        Order order = mapDtoToEntity(dto);
        return orderMapper.toDto(orderRepository.save(order));
    }

    public List<OrderDto> findAll() {
        return orderRepository.findAll().stream()
                .map(orderMapper::toDto)
                .collect(Collectors.toList());
    }

    public Optional<OrderDto> findById(Long id) {
        return orderRepository.findById(id)
                .map(orderMapper::toDto);
    }

    public List<OrderDto> findByUserId(Long userId) {
        return orderRepository.findByUserId(userId)
                .stream()
                .map(orderMapper::toDto)
                .collect(Collectors.toList());
    }

    public List<OrderDto> findByUserIdAndStatus(Long userId, String status) {
        return orderRepository.findByUserIdAndStatus(userId, status)
                .stream()
                .map(orderMapper::toDto)
                .collect(Collectors.toList());
    }

    public Optional<OrderDto> update(Long id, OrderDto dto) {
        return orderRepository.findById(id).map(existing -> {
            Order updated = mapDtoToEntity(dto);
            updated.setId(id);
            return orderMapper.toDto(orderRepository.save(updated));
        });
    }

    public boolean deleteById(Long id) {
        if (orderRepository.existsById(id)) {
            orderRepository.deleteById(id);
            return true;
        }
        return false;
    }

    private Order mapDtoToEntity(OrderDto dto) {
        Order order = orderMapper.toEntity(dto);

        if (dto.getItemIds() != null) {
            List<Item> items = itemRepository.findAllById(dto.getItemIds());
            order.setItems(items);
        }

        if (dto.getUserId() != null) {
            User user = userRepository.findById(dto.getUserId())
                    .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + dto.getUserId()));
            order.setUser(user);
        }

        return order;
    }
}