package tech.project.inventory.graphql;

import jakarta.validation.Valid;
import org.springframework.graphql.data.method.annotation.*;
import org.springframework.stereotype.Controller;
import tech.project.inventory.dto.ItemDto;
import tech.project.inventory.service.ItemService;

import jakarta.persistence.EntityNotFoundException;
import java.util.List;

@Controller
public class ItemGraphQLController {

    private final ItemService itemService;

    public ItemGraphQLController(ItemService itemService) {
        this.itemService = itemService;
    }

    @QueryMapping
    public List<ItemDto> allItems() {
        return itemService.findAll();
    }

    @QueryMapping
    public ItemDto itemById(@Argument("id") Long id) {
        return itemService.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Item not found with id: " + id));
    }

    @MutationMapping
    public ItemDto createItem(@Valid @Argument("input") ItemDto input) {
        return itemService.create(input);
    }

    @MutationMapping
    public ItemDto updateItem(@Argument("id") Long id, @Valid @Argument("input") ItemDto input) {
        return itemService.update(id, input)
                .orElseThrow(() -> new EntityNotFoundException("Item not found with id: " + id));
    }

    @MutationMapping
    public boolean deleteItem(@Argument("id") Long id) {
        return itemService.deleteById(id);
    }
}