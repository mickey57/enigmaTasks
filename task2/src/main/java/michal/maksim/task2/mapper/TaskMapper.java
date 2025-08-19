package michal.maksim.task2.mapper;

import michal.maksim.task2.dto.TaskDto;
import michal.maksim.task2.entity.Task;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", injectionStrategy = InjectionStrategy.FIELD)
public interface TaskMapper {

    @Mapping(target = "id", ignore = true)
    Task mapToTask(TaskDto taskDto);

    @Mapping(target = "id", source = "id")
    TaskDto mapToDto(Task task);
    List<TaskDto> mapListToDto(List<Task> task);
}
