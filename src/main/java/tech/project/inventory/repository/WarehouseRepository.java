package tech.project.inventory.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tech.project.inventory.model.Warehouse;

import java.util.List;
import java.util.Optional;

public interface WarehouseRepository extends JpaRepository<Warehouse, Long> {

    Optional<Warehouse> findByAddress(String address);

    List<Warehouse> findByCapacityGreaterThan(int minCapacity);

    @Query("SELECT w FROM Warehouse w WHERE SIZE(w.items) = 0")
    List<Warehouse> findEmptyWarehouses();

    @Query("SELECT w FROM Warehouse w WHERE SIZE(w.items) > :count")
    List<Warehouse> findWarehousesWithMoreThanNItems(int count);

    boolean existsByAddress(String address);

    @EntityGraph(attributePaths = "items")
    Optional<Warehouse> findWithItemsById(Long id);
}