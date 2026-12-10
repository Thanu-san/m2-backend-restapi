package kh.edu.istad.m2restapi.dto;

import java.math.BigDecimal;

public record ProductResponse(
        Integer id,
        String name,
        String description,
        BigDecimal price,
        Integer qty,
        Boolean isActive
) {
}
