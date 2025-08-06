package tech.project.inventory.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

import jakarta.validation.Valid;

public class WarehouseDto {

    private Long id;

    @NotBlank(message = "Address is required")
    private String address;

    @Min(value = 0, message = "Capacity must be zero or positive")
    private int capacity;

    private List<Long> itemIds;

    @Valid
    private List<ItemDto> items;

    public WarehouseDto() {
    }

    public WarehouseDto(Long id, String address, int capacity, List<Long> itemIds, List<ItemDto> items) {
        this.id = id;
        this.address = address;
        this.capacity = capacity;
        this.itemIds = itemIds;
        this.items = items;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public List<Long> getItemIds() {
        return itemIds;
    }

    public void setItemIds(List<Long> itemIds) {
        this.itemIds = itemIds;
    }

    public List<ItemDto> getItems() {
        return items;
    }

    public void setItems(List<ItemDto> items) {
        this.items = items;
    }
}