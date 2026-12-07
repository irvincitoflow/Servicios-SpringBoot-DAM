package mx.edu.utez.serviciosintegradoradam.controller.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaseoResponseDTO {

    private Long id;
    private Long mascotaId;
    private String nombreMascota;
    private Double distanciaMetros;
    private Long duracionSegundos;
    private Long fecha;
    private List<PuntoDTO> ruta;
}