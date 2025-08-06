package tech.project.inventory.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Warehouse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String address;

    @Min(0)
    private int capacity;

    @OneToMany(
            mappedBy = "warehouse",
            cascade = {CascadeType.PERSIST, CascadeType.MERGE},
            orphanRemoval = false,
            fetch = FetchType.LAZY
    )
    private List<Item> items = new ArrayList<>();

    public Warehouse() {
    }

    public Warehouse(Long id, String address, int capacity, List<Item> items) {
        this.id = id;
        this.address = address;
        this.capacity = capacity;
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

    public void addItem(Item item) {
        items.add(item);
        item.setWarehouse(this);
    }

    public void removeItem(Item item) {
        items.remove(item);
        item.setWarehouse(null);
    }

    public List<Item> getItems() {
        return items;
    }

    public void setItems(List<Item> items) {
        this.items = items;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Warehouse warehouse)) return false;
        return id != null && id.equals(warehouse.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

}