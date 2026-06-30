package com.example.validations.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.hibernate.validator.constraints.URL;

import jakarta.validation.Valid;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {
    private Long id;

    @NotBlank(message = "El nombre es requerido")
    @Size(min=2, max=50, message = "El nombre debe tener entre 2 y 50 caracteres")
    private String name;
    
    @URL(message = "La URL de la red social no es válida")
    private String socialMediaURL;

    @Past(message = "La fecha de nacimiento debe ser anterior a la fecha actual")
    private LocalDate birthDate;

    @DecimalMin(value = "0.01", message = "El monto debe ser mayor a 0")
    @DecimalMax(value = "9999.99", message = "El monto debe ser menor a 10000")
    private BigDecimal amount;

    @AssertTrue(message = "Debes aceptar los términos y condiciones")
    private boolean termsAccepted;

    @NotNull(message = "La dirección es requerida")
    @Valid
    private Adress adress;
}
