package tech.project.inventory.mapper;

import java.util.List;
import org.mapstruct.*;
import tech.project.inventory.dto.ItemDto;
import tech.project.inventory.model.Item;
import tech.project.inventory.model.Warehouse;

@Mapper(componentModel = "spring")
public interface ItemMapper {

    @Mapping(source = "warehouse.id", target = "warehouseId")
    ItemDto toDto(Item item);

    @Mapping(target = "warehouse", ignore = true)
    Item toEntity(ItemDto dto);

    List<ItemDto> toDtoList(List<Item> items);
    List<Item> toEntityList(List<ItemDto> dtos);

    @AfterMapping
    default void setWarehouse(@MappingTarget Item item, ItemDto dto) {
        if (dto.getWarehouseId() != null) {
            Warehouse warehouse = new Warehouse();
            warehouse.setId(dto.getWarehouseId());
            item.setWarehouse(warehouse);
        }
    }
}
