package michal.maksim.task2.repository.specification;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import michal.maksim.task2.dto.SearchCriteria;
import org.springframework.data.jpa.domain.Specification;

import java.util.Objects;

public class EnigmaSpecification<T> implements Specification<T> {
    private final SearchCriteria searchCriteria;

    public EnigmaSpecification(final SearchCriteria searchCriteria) {
        super();
        this.searchCriteria = searchCriteria;
    }

    @Override
    public Predicate toPredicate(Root<T> root, CriteriaQuery<?> query, CriteriaBuilder cb) {
        String strToSearch = searchCriteria.getValue().toString().toLowerCase();

        return switch (Objects.requireNonNull(SearchOperation.getSimpleOperation(searchCriteria.getOperation()))) {
            case CONTAINS -> cb.like(root.get(searchCriteria.getFilterKey()), "%" + strToSearch + "%");
            case DOES_NOT_CONTAIN ->
                    cb.notLike(cb.lower(root.get(searchCriteria.getFilterKey())), "%" + strToSearch + "%");
            case EQUAL -> cb.equal(cb.lower(root.get(searchCriteria.getFilterKey())), strToSearch);
            case NOT_EQUAL -> cb.notEqual(cb.lower(root.get(searchCriteria.getFilterKey())), strToSearch);
            case BEGINS_WITH -> cb.like(cb.lower(root.get(searchCriteria.getFilterKey())), strToSearch + "%");
            case DOES_NOT_BEGIN_WITH ->
                    cb.notLike(cb.lower(root.get(searchCriteria.getFilterKey())), strToSearch + "%");
            case ENDS_WITH -> cb.like(cb.lower(root.get(searchCriteria.getFilterKey())), "%" + strToSearch);
            case DOES_NOT_END_WITH -> cb.notLike(cb.lower(root.get(searchCriteria.getFilterKey())), "%" + strToSearch);
            case NULL -> cb.isNull(cb.lower(root.get(searchCriteria.getFilterKey())));
            case NOT_NULL -> cb.isNotNull(cb.lower(root.get(searchCriteria.getFilterKey())));
            case GREATER_THAN -> cb.greaterThan(cb.lower(root.get(searchCriteria.getFilterKey())), strToSearch);
            case GREATER_THAN_EQUAL ->
                    cb.greaterThanOrEqualTo(cb.lower(root.get(searchCriteria.getFilterKey())), strToSearch);
            case LESS_THAN -> cb.lessThan(cb.lower(root.get(searchCriteria.getFilterKey())), strToSearch);
            case LESS_THAN_EQUAL ->
                    cb.lessThanOrEqualTo(cb.lower(root.get(searchCriteria.getFilterKey())), strToSearch);
            default -> null;
        };

    }
}
