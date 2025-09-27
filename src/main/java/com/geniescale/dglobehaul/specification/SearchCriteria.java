package com.geniescale.dglobehaul.specification;

import lombok.*;

import java.util.Collection;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SearchCriteria {
    private String key;           // nom du champ (ex: "status.label" ou "driverContractType.label")
    private SearchOperation operation;
    private Object value;

    // Pour gérer plusieurs valeurs dans IN, NOT_IN
    private Collection<?> values;

    public SearchCriteria(String key, SearchOperation operation, Object value) {
        this.key = key;
        this.operation = operation;
        this.value = value;
    }

    public SearchCriteria(String key, SearchOperation operation, Collection<?> values) {
        this.key = key;
        this.operation = operation;
        this.values = values;
    }

}
