package michal.maksim.task2.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SearchDto {
    private List<SearchCriteria> searchCriteriaList;
    private String dataOption;
    private String sortKey;
    private String sortDirection;
    private Integer page;
    private Integer size;
}
