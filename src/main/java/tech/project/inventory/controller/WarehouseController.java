package tech.project.inventory.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import tech.project.inventory.dto.WarehouseDto;
import tech.project.inventory.service.WarehouseService;

import java.util.List;

@RestController
@RequestMapping("/api/warehouses")
@Validated
public class WarehouseController {

    private final WarehouseService warehouseService;

    public WarehouseController(WarehouseService warehouseService) {
        this.warehouseService = warehouseService;
    }

    @GetMapping
    public List<WarehouseDto> getAllWarehouses() {
        return warehouseService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<WarehouseDto> getWarehouse(@PathVariable Long id) {
        WarehouseDto dto = warehouseService.getByIdOrThrow(id);
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<WarehouseDto> createWarehouse(@Valid @RequestBody WarehouseDto dto) {
        WarehouseDto created = warehouseService.create(dto);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<WarehouseDto> updateWarehouse(@PathVariable Long id,
                                                        @Valid @RequestBody WarehouseDto dto) {
        return warehouseService.update(id, dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWarehouse(@PathVariable Long id) {
        if (warehouseService.deleteById(id)) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
