package michal.maksim.task2.service;

import lombok.RequiredArgsConstructor;
import michal.maksim.task2.dto.TaskDto;
import michal.maksim.task2.entity.Task;
import michal.maksim.task2.entity.User;
import michal.maksim.task2.mapper.TaskMapper;
import michal.maksim.task2.repository.TaskRepository;
import michal.maksim.task2.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {
    private final TaskMapper taskMapper;
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    @Transactional
    public void addUser(TaskDto taskDto) {
        taskRepository.save(taskMapper.mapToTask(taskDto));
    }

    @Transactional
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    @Transactional
    public TaskDto updateTask(Long id, TaskDto taskDto) {
        taskRepository.findById(id).orElseThrow(() -> new RuntimeException("Task does not exist"));
        Task updatedTask = taskMapper.mapToTask(taskDto);
        updatedTask.setId(id);
        return taskMapper.mapToDto(taskRepository.save(updatedTask));
    }

    @Transactional(readOnly = true)
    public Page<TaskDto> findBySearchCriteria(Specification<Task> spec, Pageable pageable) {
        Page<Task> userList = taskRepository.findAll(spec, pageable);
        List<TaskDto> taskDtoList = taskMapper.mapListToDto(userList.stream().toList());
        return new PageImpl<>(taskDtoList, pageable, taskDtoList.size());
    }

    @Transactional
    public TaskDto updateStatus(Long id, Task.Status status) {
        Task task = taskRepository.findById(id).orElseThrow(() -> new RuntimeException("Task does not exist"));
        task.setStatus(status);
        return taskMapper.mapToDto(task);
    }

    @Transactional
    public TaskDto assignUser(Long taskId, Long userId) {
        Task task = taskRepository.findById(taskId).orElseThrow(() -> new RuntimeException("Task does not exist"));
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User does not exist"));
        task.getAssignedUsers().add(user);
        return taskMapper.mapToDto(task);
    }
}
