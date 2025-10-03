package com.lab.Fd_module.dto;

import com.lab.Fd_module.enums.CompoundingFrequency;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
public class OpenFdRequest {
    @NotNull
    private UUID customerId;

    @NotNull
    private UUID productId;

    @NotNull
    @DecimalMin(value = "1000.00")
    private BigDecimal principalAmount;

    @NotNull
    @Min(1)
    private Integer termDays;

    @NotNull
    private CompoundingFrequency compoundingFrequency;

    @NotNull
    private Boolean autoRenewal;
}