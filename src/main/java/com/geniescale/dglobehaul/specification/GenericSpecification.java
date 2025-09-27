package com.geniescale.dglobehaul.specification;

import jakarta.persistence.criteria.*;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class GenericSpecification<T> implements Specification<T> {

    private final List<SearchCriteria> criteriaList;
    private final List<String> fetchRelations;

    public GenericSpecification() {
        this.criteriaList = new ArrayList<>();
        this.fetchRelations = new ArrayList<>();
    }

    public GenericSpecification(List<SearchCriteria> criteriaList) {
        this.criteriaList = criteriaList;
        this.fetchRelations = new ArrayList<>();
    }

    public GenericSpecification(List<SearchCriteria> criteriaList, List<String> fetchRelations) {
        this.criteriaList = criteriaList;
        this.fetchRelations = fetchRelations != null ? fetchRelations : new ArrayList<>();
    }

    public void add(SearchCriteria criteria) {
        criteriaList.add(criteria);
    }

    public void addFetchRelation(String relation) {
        fetchRelations.add(relation);
    }

    @Override
    public Predicate toPredicate(Root<T> root, CriteriaQuery<?> query, CriteriaBuilder cb) {
        List<Predicate> predicates = new ArrayList<>();

        // ⚡ Ajouter les fetch pour éviter LazyInitializationException
        if (query.getResultType() != Long.class && query.getResultType() != long.class) {
            for (String relation : fetchRelations) {
                root.fetch(relation, JoinType.LEFT);
            }
        }

        for (SearchCriteria criteria : criteriaList) {
            String[] keys = criteria.getKey().split("\\."); // ex: status.label
            Path<?> path = root;
            Join<?, ?> join = null;

            for (int i = 0; i < keys.length; i++) {
                String key = keys[i];
                if (i < keys.length - 1) {
                    From<?, ?> from = (From<?, ?>) path;
                    join = from.getJoins().stream()
                            .filter(j -> j.getAttribute().getName().equals(key))
                            .findFirst()
                            .orElseGet(() -> from.join(key, JoinType.LEFT));
                    path = join;
                } else {
                    path = path.get(key);
                }
            }

            switch (criteria.getOperation()) {
                case EQUAL -> predicates.add(cb.equal(path, criteria.getValue()));
                case NOT_EQUAL -> predicates.add(cb.notEqual(path, criteria.getValue()));
                case GREATER_THAN -> predicates.add(cb.greaterThan(path.as(Comparable.class), (Comparable) criteria.getValue()));
                case GREATER_THAN_OR_EQUAL -> predicates.add(cb.greaterThanOrEqualTo(path.as(Comparable.class), (Comparable) criteria.getValue()));
                case LESS_THAN -> predicates.add(cb.lessThan(path.as(Comparable.class), (Comparable) criteria.getValue()));
                case LESS_THAN_OR_EQUAL -> predicates.add(cb.lessThanOrEqualTo(path.as(Comparable.class), (Comparable) criteria.getValue()));
                case LIKE -> predicates.add(cb.like(cb.lower(path.as(String.class)), "%" + criteria.getValue().toString().toLowerCase() + "%"));
                case NOT_LIKE -> predicates.add(cb.notLike(cb.lower(path.as(String.class)), "%" + criteria.getValue().toString().toLowerCase() + "%"));
                case STARTS_WITH -> predicates.add(cb.like(cb.lower(path.as(String.class)), criteria.getValue().toString().toLowerCase() + "%"));
                case ENDS_WITH -> predicates.add(cb.like(cb.lower(path.as(String.class)), "%" + criteria.getValue().toString().toLowerCase()));
                case IN -> {
                    Collection<?> values = criteria.getValues();
                    if (values != null && !values.isEmpty()) {
                        predicates.add(path.in(values));
                    }
                }
                case NOT_IN -> {
                    Collection<?> values = criteria.getValues();
                    if (values != null && !values.isEmpty()) {
                        predicates.add(cb.not(path.in(values)));
                    }
                }
                case IS_NULL -> predicates.add(cb.isNull(path));
                case IS_NOT_NULL -> predicates.add(cb.isNotNull(path));
            }
        }

        return cb.and(predicates.toArray(new Predicate[0]));
    }
}
