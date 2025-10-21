package com.springreports.springbootwithjasperreports.dtos;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TaskDTO {
    private Long id;
    private String description;
    private boolean completed;
}
