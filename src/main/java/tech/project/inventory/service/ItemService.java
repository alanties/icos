package tech.project.inventory.service;

import org.springframework.stereotype.Service;
import tech.project.inventory.dto.ItemDto;
import tech.project.inventory.mapper.ItemMapper;
import tech.project.inventory.model.Item;
import tech.project.inventory.model.Warehouse;
import tech.project.inventory.repository.ItemRepository;
import tech.project.inventory.repository.WarehouseRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ItemService {

    private final ItemRepository itemRepository;
    private final WarehouseRepository warehouseRepository;
    private final ItemMapper itemMapper;

    public ItemService(ItemRepository itemRepository,
                       WarehouseRepository warehouseRepository,
                       ItemMapper itemMapper) {
        this.itemRepository = itemRepository;
        this.warehouseRepository = warehouseRepository;
        this.itemMapper = itemMapper;
    }

    public ItemDto create(ItemDto dto) {
        Item item = itemMapper.toEntity(dto);

        if (dto.getWarehouseId() != null) {
            Warehouse warehouse = findWarehouseOrThrow(dto.getWarehouseId());
            item.setWarehouse(warehouse);
        }

        return itemMapper.toDto(itemRepository.save(item));
    }

    public List<ItemDto> findAll() {
        return itemRepository.findAll()
                .stream()
                .map(itemMapper::toDto)
                .toList();
    }

    public Optional<ItemDto> findById(Long id) {
        return itemRepository.findById(id)
                .map(itemMapper::toDto);
    }

    public Optional<ItemDto> update(Long id, ItemDto dto) {
        return itemRepository.findById(id).map(existing -> {
            Item updated = itemMapper.toEntity(dto);
            updated.setId(id);

            if (dto.getWarehouseId() != null) {
                Warehouse warehouse = findWarehouseOrThrow(dto.getWarehouseId());
                updated.setWarehouse(warehouse);
            }

            return itemMapper.toDto(itemRepository.save(updated));
        });
    }

    public boolean deleteById(Long id) {
        if (itemRepository.existsById(id)) {
            itemRepository.deleteById(id);
            return true;
        }
        return false;
    }

    private Warehouse findWarehouseOrThrow(Long warehouseId) {
        return warehouseRepository.findById(warehouseId)
                .orElseThrow(() -> new IllegalArgumentException("Warehouse not found with id: " + warehouseId));
    }
}