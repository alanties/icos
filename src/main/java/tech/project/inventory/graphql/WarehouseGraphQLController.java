package tech.project.inventory.graphql;

import jakarta.validation.Valid;
import org.springframework.graphql.data.method.annotation.*;
import org.springframework.stereotype.Controller;
import org.springframework.validation.annotation.Validated;
import tech.project.inventory.dto.WarehouseDto;
import tech.project.inventory.service.WarehouseService;

import jakarta.persistence.EntityNotFoundException;
import java.util.List;

@Controller
@Validated
public class WarehouseGraphQLController {

    private final WarehouseService warehouseService;

    public WarehouseGraphQLController(WarehouseService warehouseService) {
        this.warehouseService = warehouseService;
    }

    @QueryMapping
    public List<WarehouseDto> allWarehouses() {
        return warehouseService.findAll();
    }

    @QueryMapping
    public WarehouseDto warehouseById(@Argument("id") Long id) {
        return warehouseService.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Warehouse not found with id: " + id));
    }

    @MutationMapping
    public WarehouseDto createWarehouse(@Valid @Argument("input") WarehouseDto input) {
        return warehouseService.create(input);
    }

    @MutationMapping
    public WarehouseDto updateWarehouse(@Argument("id") Long id, @Valid @Argument("input") WarehouseDto input) {
        return warehouseService.update(id, input)
                .orElseThrow(() -> new EntityNotFoundException("Warehouse not found with id: " + id));
    }

    @MutationMapping
    public boolean deleteWarehouse(@Argument("id") Long id) {
        return warehouseService.deleteById(id);
    }
}