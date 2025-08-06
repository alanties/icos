package tech.project.inventory.mapper;

import org.mapstruct.*;
import tech.project.inventory.dto.WarehouseDto;
import tech.project.inventory.model.Item;
import tech.project.inventory.model.Warehouse;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring", uses = {ItemMapper.class})
public interface WarehouseMapper {

    @Mapping(source = "items", target = "itemIds", qualifiedByName = "itemListToIdList")
    WarehouseDto toDto(Warehouse warehouse);

    List<WarehouseDto> toDtoList(List<Warehouse> warehouses);

    @Mapping(target = "items", ignore = true)
    Warehouse toEntity(WarehouseDto dto);

    @Named("itemListToIdList")
    static List<Long> mapItemsToIds(List<Item> items) {
        if (items == null) return null;
        return items.stream()
                .map(Item::getId)
                .collect(Collectors.toList());
    }
}