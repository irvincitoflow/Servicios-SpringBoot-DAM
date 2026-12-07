package mx.edu.utez.serviciosintegradoradam.service;

import lombok.RequiredArgsConstructor;
import mx.edu.utez.serviciosintegradoradam.controller.dto.MascotaRequestDTO;
import mx.edu.utez.serviciosintegradoradam.controller.dto.MascotaResponseDTO;
import mx.edu.utez.serviciosintegradoradam.exception.NotFoundException;
import mx.edu.utez.serviciosintegradoradam.model.Mascota;
import mx.edu.utez.serviciosintegradoradam.model.Usuario;
import mx.edu.utez.serviciosintegradoradam.repository.MascotaRepository;
import mx.edu.utez.serviciosintegradoradam.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MascotaService {

    private final MascotaRepository mascotaRepository;
    private final UsuarioRepository usuarioRepository;

    @Transactional(readOnly = true)
    public List<MascotaResponseDTO> listar(Long usuarioId) {
        return mascotaRepository.findByUsuarioId(usuarioId).stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public MascotaResponseDTO crear(Long usuarioId, MascotaRequestDTO req) {
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new NotFoundException("Usuario no encontrado"));
        Mascota m = new Mascota();
        m.setUsuario(usuario);
        aplicar(m, req);
        return toResponse(mascotaRepository.save(m));
    }

    @Transactional
    public MascotaResponseDTO editar(Long usuarioId, Long mascotaId, MascotaRequestDTO req) {
        Mascota m = buscar(usuarioId, mascotaId);
        aplicar(m, req);
        return toResponse(mascotaRepository.save(m));
    }

    @Transactional
    public void eliminar(Long usuarioId, Long mascotaId) {
        mascotaRepository.delete(buscar(usuarioId, mascotaId));
    }

    private Mascota buscar(Long usuarioId, Long mascotaId) {
        return mascotaRepository.findByIdAndUsuarioId(mascotaId, usuarioId)
                .orElseThrow(() -> new NotFoundException("Mascota no encontrada"));
    }

    private void aplicar(Mascota m, MascotaRequestDTO req) {
        m.setNombre(req.getNombre().trim());
        m.setEspecie(req.getEspecie().trim());
        m.setRaza(req.getRaza() == null ? "" : req.getRaza().trim());
        m.setEdad(req.getEdad());
        m.setPeso(req.getPeso());
    }

    private MascotaResponseDTO toResponse(Mascota m) {
        return new MascotaResponseDTO(m.getId(), m.getNombre(), m.getEspecie(), m.getRaza(), m.getEdad(), m.getPeso());
    }
}