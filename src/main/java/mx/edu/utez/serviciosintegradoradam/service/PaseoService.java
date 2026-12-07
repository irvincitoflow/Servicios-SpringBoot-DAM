package mx.edu.utez.serviciosintegradoradam.service;

import lombok.RequiredArgsConstructor;
import mx.edu.utez.serviciosintegradoradam.controller.dto.PaseoRequestDTO;
import mx.edu.utez.serviciosintegradoradam.controller.dto.PaseoResponseDTO;
import mx.edu.utez.serviciosintegradoradam.controller.dto.PuntoDTO;
import mx.edu.utez.serviciosintegradoradam.exception.NotFoundException;
import mx.edu.utez.serviciosintegradoradam.model.Mascota;
import mx.edu.utez.serviciosintegradoradam.model.Paseo;
import mx.edu.utez.serviciosintegradoradam.model.PuntoRuta;
import mx.edu.utez.serviciosintegradoradam.repository.MascotaRepository;
import mx.edu.utez.serviciosintegradoradam.repository.PaseoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PaseoService {

    private final PaseoRepository paseoRepository;
    private final MascotaRepository mascotaRepository;

    @Transactional(readOnly = true)
    public List<PaseoResponseDTO> listar(Long usuarioId) {
        return paseoRepository.findByMascota_Usuario_IdOrderByFechaDesc(usuarioId).stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public PaseoResponseDTO obtener(Long usuarioId, Long paseoId) {
        Paseo p = paseoRepository.findByIdAndMascota_Usuario_Id(paseoId, usuarioId)
                .orElseThrow(() -> new NotFoundException("Paseo no encontrado"));
        return toResponse(p);
    }

    @Transactional
    public PaseoResponseDTO crear(Long usuarioId, PaseoRequestDTO req) {
        Mascota mascota = mascotaRepository.findByIdAndUsuarioId(req.getMascotaId(), usuarioId)
                .orElseThrow(() -> new NotFoundException("Mascota no encontrada"));

        Paseo p = new Paseo();
        p.setMascota(mascota);
        p.setDistanciaMetros(req.getDistanciaMetros());
        p.setDuracionSegundos(req.getDuracionSegundos());
        p.setFecha(req.getFecha());

        for (int i = 0; i < req.getRuta().size(); i++) {
            PuntoDTO d = req.getRuta().get(i);
            PuntoRuta punto = new PuntoRuta();
            punto.setPaseo(p);
            punto.setOrden(i);
            punto.setLat(d.getLat());
            punto.setLng(d.getLng());
            p.getRuta().add(punto);
        }
        return toResponse(paseoRepository.save(p));
    }

    private PaseoResponseDTO toResponse(Paseo p) {
        List<PuntoDTO> ruta = p.getRuta().stream()
                .map(r -> new PuntoDTO(r.getLat(), r.getLng()))
                .toList();
        return new PaseoResponseDTO(
                p.getId(),
                p.getMascota().getId(),
                p.getMascota().getNombre(),
                p.getDistanciaMetros(),
                p.getDuracionSegundos(),
                p.getFecha(),
                ruta
        );
    }
    @Transactional
    public void eliminar(Long usuarioId, Long paseoId) {
        Paseo p = paseoRepository.findByIdAndMascota_Usuario_Id(paseoId, usuarioId)
                .orElseThrow(() -> new NotFoundException("Paseo no encontrado"));
        paseoRepository.delete(p);
    }
}
