package michal.maksim.task2.dto;

import lombok.Builder;
import lombok.Data;
import michal.maksim.task2.entity.User;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Data
@Builder
public class TaskDto {
    private Long id;
    private String title;
    private String description;
    private String status;
    private LocalDate endDate;
    private Set<User> assignedUsers = new HashSet<>();
}
