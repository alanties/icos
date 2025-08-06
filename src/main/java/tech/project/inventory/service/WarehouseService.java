package tech.project.inventory.service;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.project.inventory.dto.WarehouseDto;
import tech.project.inventory.mapper.WarehouseMapper;
import tech.project.inventory.model.Item;
import tech.project.inventory.model.Warehouse;
import tech.project.inventory.repository.ItemRepository;
import tech.project.inventory.repository.WarehouseRepository;

import java.util.List;
import java.util.Optional;

@Service
public class WarehouseService {

    private final WarehouseRepository warehouseRepository;
    private final ItemRepository itemRepository;
    private final WarehouseMapper warehouseMapper;

    public WarehouseService(WarehouseRepository warehouseRepository,
                            ItemRepository itemRepository,
                            WarehouseMapper warehouseMapper) {
        this.warehouseRepository = warehouseRepository;
        this.itemRepository = itemRepository;
        this.warehouseMapper = warehouseMapper;
    }

    public WarehouseDto create(WarehouseDto dto) {
        if (warehouseRepository.existsByAddress(dto.getAddress())) {
            throw new IllegalArgumentException("Warehouse with this address already exists.");
        }
        Warehouse entity = warehouseMapper.toEntity(dto);
        Warehouse saved = warehouseRepository.save(entity);
        return warehouseMapper.toDto(saved);
    }

    public List<WarehouseDto> findAll() {
        return warehouseMapper.toDtoList(warehouseRepository.findAll());
    }

    public Optional<WarehouseDto> findById(Long id) {
        return warehouseRepository.findWithItemsById(id)
                .map(warehouseMapper::toDto);
    }

    public Optional<WarehouseDto> update(Long id, WarehouseDto dto) {
        return warehouseRepository.findWithItemsById(id).map(existing -> {
            existing.setAddress(dto.getAddress());
            existing.setCapacity(dto.getCapacity());
            return warehouseMapper.toDto(warehouseRepository.save(existing));
        });
    }

    public WarehouseDto getByIdOrThrow(Long id) {
        return warehouseRepository.findWithItemsById(id)
                .map(warehouseMapper::toDto)
                .orElseThrow(() -> new EntityNotFoundException("Warehouse with id " + id + " not found"));
    }

    private void detachItemsFromWarehouse(List<Item> items) {
        for (Item item : items) {
            item.setWarehouse(null);
        }
        itemRepository.saveAll(items);
    }

    @Transactional
    public boolean deleteById(Long id) {
        Optional<Warehouse> optionalWarehouse = warehouseRepository.findWithItemsById(id);
        if (optionalWarehouse.isEmpty()) {
            return false;
        }

        Warehouse warehouse = optionalWarehouse.get();
        detachItemsFromWarehouse(warehouse.getItems());
        warehouseRepository.delete(warehouse);
        return true;
    }
}
