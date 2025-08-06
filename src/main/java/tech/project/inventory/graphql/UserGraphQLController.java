package tech.project.inventory.graphql;

import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import org.springframework.graphql.data.method.annotation.*;
import org.springframework.stereotype.Controller;
import org.springframework.validation.annotation.Validated;
import tech.project.inventory.dto.UserDto;
import tech.project.inventory.service.UserService;

import java.util.List;

@Controller
@Validated
public class UserGraphQLController {

    private final UserService userService;

    public UserGraphQLController(UserService userService) {
        this.userService = userService;
    }

    @QueryMapping
    public List<UserDto> allUsers() {
        return userService.findAll();
    }

    @QueryMapping
    public UserDto userById(@Argument("id") Long id) {
        return userService.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found with id: " + id));
    }

    @QueryMapping
    public UserDto userByEmail(@Argument("email") String email) {
        return userService.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("User not found with email: " + email));
    }

    @MutationMapping
    public UserDto createUser(@Valid @Argument("input") UserDto input) {
        return userService.create(input);
    }

    @MutationMapping
    public UserDto updateUser(@Argument("id") Long id, @Valid @Argument("input") UserDto input) {
        return userService.update(id, input)
                .orElseThrow(() -> new EntityNotFoundException("User not found with id: " + id));
    }

    @MutationMapping
    public boolean deleteUser(@Argument("id") Long id) {
        return userService.deleteById(id);
    }
}