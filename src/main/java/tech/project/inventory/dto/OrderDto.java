package tech.project.inventory.dto;

import java.time.LocalDateTime;
import java.util.List;

public class OrderDto {

    private Long id;
    private LocalDateTime orderDate;
    private String status;

    private List<Long> itemIds;
    private Long userId;

    private List<ItemDto> items;
    private UserDto user;

    public OrderDto() {
    }

    public OrderDto(Long id, LocalDateTime orderDate, String status, List<Long> itemIds, Long userId) {
        this.id = id;
        this.orderDate = orderDate;
        this.status = status;
        this.itemIds = itemIds;
        this.userId = userId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<Long> getItemIds() {
        return itemIds;
    }

    public void setItemIds(List<Long> itemIds) {
        this.itemIds = itemIds;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public List<ItemDto> getItems() {
        return items;
    }

    public void setItems(List<ItemDto> items) {
        this.items = items;
    }

    public UserDto getUser() {
        return user;
    }

    public void setUser(UserDto user) {
        this.user = user;
    }
}