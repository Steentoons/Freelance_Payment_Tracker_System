package com.steentoons.fintech_system.common.api_response;

import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse<T> {
    private T data;
    private Meta metadata;
    private Integer affected_records;
    private Long all_records;
}
