package michal.maksim.task2.service;

import lombok.RequiredArgsConstructor;
import michal.maksim.task2.dto.UserDto;
import michal.maksim.task2.entity.Task;
import michal.maksim.task2.entity.User;
import michal.maksim.task2.mapper.UserMapper;
import michal.maksim.task2.repository.TaskRepository;
import michal.maksim.task2.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserMapper userMapper;
    private final UserRepository userRepository;
    private final TaskRepository taskRepository;

    @Transactional
    public void addUser(UserDto userDto) {
        userRepository.save(userMapper.mapToUser(userDto));
    }

    @Transactional
    public void deleteUser(Long id) {
        List<Task> tasks = taskRepository.findAll();
        tasks.forEach( task -> {
            task.getAssignedUsers().removeIf(u -> u.getId().equals(id));
        });

        userRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public Page<UserDto> findBySearchCriteria(Specification<User> spec, Pageable pageable) {
        Page<User> userList = userRepository.findAll(spec, pageable);
        List<UserDto> userDtoList = userMapper.mapListToDto(userList.stream().toList());
        return new PageImpl<>(userDtoList, pageable, userDtoList.size());
    }
}
