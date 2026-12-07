package mx.edu.utez.serviciosintegradoradam.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import mx.edu.utez.serviciosintegradoradam.controller.dto.MascotaRequestDTO;
import mx.edu.utez.serviciosintegradoradam.controller.dto.MascotaResponseDTO;
import mx.edu.utez.serviciosintegradoradam.service.MascotaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios/{usuarioId}/mascotas")
@RequiredArgsConstructor
public class MascotaController {

    private final MascotaService mascotaService;

    @GetMapping
    public List<MascotaResponseDTO> listar(@PathVariable Long usuarioId) {
        return mascotaService.listar(usuarioId);
    }

    @PostMapping
    public ResponseEntity<MascotaResponseDTO> crear(@PathVariable Long usuarioId,
                                                 @Valid @RequestBody MascotaRequestDTO req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(mascotaService.crear(usuarioId, req));
    }

    @PutMapping("/{mascotaId}")
    public MascotaResponseDTO editar(@PathVariable Long usuarioId,
                                  @PathVariable Long mascotaId,
                                  @Valid @RequestBody MascotaRequestDTO req) {
        return mascotaService.editar(usuarioId, mascotaId, req);
    }

    @DeleteMapping("/{mascotaId}")
    public ResponseEntity<Void> eliminar(@PathVariable Long usuarioId, @PathVariable Long mascotaId) {
        mascotaService.eliminar(usuarioId, mascotaId);
        return ResponseEntity.noContent().build();
    }
}
