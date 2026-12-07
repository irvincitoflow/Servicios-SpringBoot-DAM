package mx.edu.utez.serviciosintegradoradam.controller.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

import java.util.List;

@Data
public class PaseoRequestDTO {

    @NotNull(message = "El id de la mascota es obligatorio")
    private Long mascotaId;

    @NotNull(message = "La distancia no puede ser null")
    @PositiveOrZero(message = "La distancia no puede ser menor a 0")
    private Double distanciaMetros;

    @NotNull(message = "La duracion no puede ser null")
    @PositiveOrZero(message = "La duracion no puede ser menor a 0")
    private Long duracionSegundos;

    @NotNull(message = "La fecha no puede ser null")
    @PositiveOrZero(message = "La fecha no es valida")
    private Long fecha;

    @Valid
    @NotNull(message = "La ruta no puede ser null")
    private List<PuntoDTO> ruta;
}