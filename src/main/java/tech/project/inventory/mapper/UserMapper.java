package tech.project.inventory.mapper;

import org.mapstruct.Mapper;
import tech.project.inventory.dto.UserDto;
import tech.project.inventory.model.User;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserDto toDto(User user);

    User toEntity(UserDto userDto);

    List<UserDto> toDtoList(List<User> users);

    List<User> toEntityList(List<UserDto> dtos);
}