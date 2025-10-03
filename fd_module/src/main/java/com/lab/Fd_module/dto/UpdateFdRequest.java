package com.lab.Fd_module.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateFdRequest {
    @NotNull
    private Boolean autoRenewal;
}