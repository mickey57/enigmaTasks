package michal.maksim.task2.controller;


import lombok.RequiredArgsConstructor;
import michal.maksim.task2.dto.UserDto;
import michal.maksim.task2.dto.SearchDto;
import michal.maksim.task2.entity.User;
import michal.maksim.task2.repository.specification.SpecificationBuilder;
import michal.maksim.task2.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

@RestController
@RequestMapping("api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/search")
    public ResponseEntity<Page<UserDto>> searchWorkers(@RequestBody SearchDto searchDto) {
        SpecificationBuilder<User> builder = new SpecificationBuilder<>();
        if(Objects.nonNull(searchDto.getSearchCriteriaList())) {
            searchDto.getSearchCriteriaList().forEach(cr -> {
                cr.setDataOption(searchDto.getDataOption());
                builder.with(cr);
            });
        }

        String sortField = searchDto.getSortKey();
        String sortDirection = searchDto.getSortDirection().equalsIgnoreCase("desc") ? "desc" : "asc";
        Sort.Direction direction = sortDirection.equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC;
        Pageable pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize(), Sort.by(direction, sortField));

        Page<UserDto> usersDto = userService.findBySearchCriteria(builder.build(), pageable);
        return new ResponseEntity<>(usersDto, HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<String> addUser(@RequestBody UserDto userDto) {
        userService.addUser(userDto);
        return ResponseEntity.ok("User added");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUSer(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok("User deleted");
    }


}
