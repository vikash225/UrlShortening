package com.UrlShortening.specifications;

import com.UrlShortening.entities.UrlShortEntities;
import org.springframework.data.jpa.domain.Specification;

public class UrlShortSpecifications {
    public static Specification<UrlShortEntities> hashCharCode(String charCode)
    {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("charCode"),charCode);
    }
}
