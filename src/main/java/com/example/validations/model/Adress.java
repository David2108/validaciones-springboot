package com.example.validations.model;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Adress {
    @NotBlank(message = "La calle es requerida")
    private String street;
    @NotBlank(message = "La ciudad es requerida")
    private String city;
}
