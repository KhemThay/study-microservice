package mptc.khay.commoncore.core;

import lombok.Builder;

import java.util.List;

@Builder
public record PageResponse<T>(
        List<T> items,
        int page,
        int size,
        int totalPages,
        long totalElements,
        boolean hasNext
) {
}
