package com.example.mutilpartfilemanagement.model.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookUpdateStockDTO {
    @Valid
    @Min(value = 0, message = "Stock must be non-negative integer")
    private Integer stock;
}
