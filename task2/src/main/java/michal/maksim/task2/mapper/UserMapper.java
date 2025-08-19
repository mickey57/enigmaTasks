package michal.maksim.task2.mapper;

import michal.maksim.task2.dto.UserDto;
import michal.maksim.task2.entity.User;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", injectionStrategy = InjectionStrategy.FIELD)
public interface UserMapper {

    @Mapping(target = "id", ignore = true)
    User mapToUser(UserDto userDto);

    @Mapping(target = "id", source = "id")
    UserDto mapToDto(User user);
    List<UserDto> mapListToDto(List<User> users);
}
