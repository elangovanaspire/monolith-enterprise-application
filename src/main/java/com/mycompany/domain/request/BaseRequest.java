package com.mycompany.domain.request;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public abstract class BaseRequest implements Serializable {
    @NotNull(message = "Facility ID is required")
    private String facilityId;
}
