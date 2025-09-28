package com.capstone.mind.backend.util;

import com.capstone.mind.backend.dto.PaginationResponse;
import org.springframework.data.domain.Page;

public class PaginationUtils {

    public static <T> PaginationResponse<T> buildResponse(Page<T> page) {
        return PaginationResponse.<T>builder()
                .content(page.getContent())
                .pageNumber(page.getNumber())
                .pageSize(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .last(page.isLast())
                .build();
    }
}
