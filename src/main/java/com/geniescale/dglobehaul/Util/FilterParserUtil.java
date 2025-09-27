package com.geniescale.dglobehaul.Util;

import com.geniescale.dglobehaul.specification.SearchCriteria;
import com.geniescale.dglobehaul.specification.SearchOperation;

import java.util.*;

public class FilterParserUtil {

    /**
     * Convertit les paramètres GET en liste de SearchCriteria pour GenericSpecification.
     * Format attendu : clé=OPERATION:valeur
     * Exemples :
     *   label=LIKE:dash
     *   description=STARTS_WITH:Page
     *   id=IN:1,2,3
     */
    public static List<SearchCriteria> parseFilters(Map<String, String> params) {
        List<SearchCriteria> criteriaList = new ArrayList<>();

        for (Map.Entry<String, String> entry : params.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();

            // Vérifier si le format OPERATION:valeur est présent
            if (value.contains(":")) {
                String[] parts = value.split(":", 2); // séparer opération et valeur
                String op = parts[0].toUpperCase();   // EQUAL, LIKE, IN, etc.
                String val = parts[1];

                SearchOperation operation = SearchOperation.valueOf(op);

                // Pour IN ou NOT_IN, convertir la valeur en liste
                if (operation == SearchOperation.IN || operation == SearchOperation.NOT_IN) {
                    List<String> values = Arrays.asList(val.split(",")); // séparer par virgule
                    criteriaList.add(new SearchCriteria(key, operation, values));
                } else if (operation == SearchOperation.EQUAL && ("true".equalsIgnoreCase(val) || "false".equalsIgnoreCase(val))) {
                    // Pour les booléens, convertir en Boolean
                    criteriaList.add(new SearchCriteria(key, operation, Boolean.valueOf(val)));
                } else {
                    criteriaList.add(new SearchCriteria(key, operation, val));
                }
            } else {
                // Par défaut : EQUAL
                criteriaList.add(new SearchCriteria(key, SearchOperation.EQUAL, value));
            }
        }

        return criteriaList;
    }
}
