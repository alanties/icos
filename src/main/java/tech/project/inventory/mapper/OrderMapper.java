package tech.project.inventory.mapper;

import org.mapstruct.*;
import tech.project.inventory.dto.OrderDto;
import tech.project.inventory.model.Item;
import tech.project.inventory.model.Order;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring", uses = {ItemMapper.class})
public interface OrderMapper {

    @Mapping(source = "user.id", target = "userId")
    @Mapping(target = "itemIds", expression = "java(mapItemsToIds(order.getItems()))")
    OrderDto toDto(Order order);

    @Mapping(source = "userId", target = "user.id")
    @Mapping(target = "items", ignore = true)
    Order toEntity(OrderDto dto);

    List<OrderDto> toDtoList(List<Order> orders);
    List<Order> toEntityList(List<OrderDto> dtos);

    default List<Long> mapItemsToIds(List<Item> items) {
        if (items == null) return null;
        return items.stream()
                .map(Item::getId)
                .collect(Collectors.toList());
    }
}