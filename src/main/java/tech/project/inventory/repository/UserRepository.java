package tech.project.inventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tech.project.inventory.model.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
    List<User> findByRole(String role);
    List<User> findByUsernameContainingIgnoreCase(String part);
    boolean existsByEmail(String email);
    boolean existsByUsername(String username);
}
