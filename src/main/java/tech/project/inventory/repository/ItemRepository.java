package tech.project.inventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tech.project.inventory.model.Item;

/**
 * Repository interface for Item entity.
 * Notes (Query by Example and utility methods):
 * // Example usage for dynamic filtering:
 * Item probe = new Item(); // set properties to filter
 * ExampleMatcher matcher = ExampleMatcher.matching()
 *     .withIgnoreNullValues();
 * Example<Item> example = Example.of(probe, matcher);
 * itemRepository.findAll(example); // dynamic search
 * itemRepository.findAll(example, Sort.by("price")); // with sorting
 * Common JpaRepository methods worth knowing:
 * - getReferenceById(id): lazy-load reference without hitting DB immediately
 * - getById(id): similar to getReferenceById (may be deprecated depending on version)
 * - flush(): forces pending changes to be written to DB
 * - saveAndFlush(entity): saves and flushes in one step
 * - saveAllAndFlush(entities): bulk save and flush
 * - deleteInBatch(entities): delete multiple entities efficiently
 * - deleteAllByIdInBatch(ids): bulk delete by ID
 * - deleteAllInBatch(): delete all entries from table
 * - deleteAllInBatch(entities): delete specific batch
 */
public interface ItemRepository extends JpaRepository<Item, Long> {

}
