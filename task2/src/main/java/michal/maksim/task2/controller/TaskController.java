package michal.maksim.task2.controller;

import lombok.RequiredArgsConstructor;
import michal.maksim.task2.dto.SearchDto;
import michal.maksim.task2.dto.TaskDto;
import michal.maksim.task2.entity.Task;
import michal.maksim.task2.repository.specification.SpecificationBuilder;
import michal.maksim.task2.service.TaskService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

@RestController
@RequestMapping("api/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @PostMapping("/search")
    public ResponseEntity<Page<TaskDto>> searchTasks(@RequestBody SearchDto searchDto) {
        SpecificationBuilder<Task> builder = new SpecificationBuilder<>();
        if (Objects.nonNull(searchDto.getSearchCriteriaList())) {
            searchDto.getSearchCriteriaList().forEach(cr -> {
                cr.setDataOption(searchDto.getDataOption());
                builder.with(cr);
            });
        }

        String sortField = searchDto.getSortKey();
        String sortDirection = searchDto.getSortDirection().equalsIgnoreCase("desc") ? "desc" : "asc";
        Sort.Direction direction = sortDirection.equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC;
        Pageable pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize(), Sort.by(direction, sortField));

        Page<TaskDto> taskDto = taskService.findBySearchCriteria(builder.build(), pageable);
        return new ResponseEntity<>(taskDto, HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<String> addTask(@RequestBody TaskDto taskDto) {
        taskService.addUser(taskDto);
        return ResponseEntity.ok("Task added");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.ok("Task deleted");
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskDto> updateTask(@PathVariable Long id, @RequestBody TaskDto taskDto) {
        TaskDto task = taskService.updateTask(id, taskDto);
        return ResponseEntity.ok(task);

    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<TaskDto> updateStatus(@PathVariable Long id, @RequestParam Task.Status status) {
        return ResponseEntity.ok(taskService.updateStatus(id, status));
    }

    @PatchMapping("/{taskId}/assign/{userId}")
    public ResponseEntity<TaskDto> assignUser(@PathVariable Long taskId, @PathVariable Long userId) {
        return ResponseEntity.ok(taskService.assignUser(taskId, userId));
    }


}
