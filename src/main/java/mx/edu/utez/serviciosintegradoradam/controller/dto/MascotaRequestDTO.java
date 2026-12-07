package mx.edu.utez.serviciosintegradoradam.controller.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
public class MascotaRequestDTO {

    @NotBlank(message = "El nombre no puede estar vacio")
    private String nombre;

    @NotBlank(message = "La especie no puede estar vacia")
    private String especie;

    private String raza;

    @NotNull(message = "La edad no puede ser null")
    @Min(value = 0, message = "La edad no puede ser menor a 0")
    private Integer edad;

    @NotNull(message = "El peso no puede ser null")
    @PositiveOrZero(message = "El peso no puede ser menor a 0")
    private Double peso;
}
