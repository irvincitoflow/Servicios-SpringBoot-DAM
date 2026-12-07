package mx.edu.utez.serviciosintegradoradam.controller.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PuntoDTO {

    @NotNull(message = "La latitud no puede ser null")
    private Double lat;

    @NotNull(message = "La longitud no puede ser null")
    private Double lng;
}