package mx.edu.utez.serviciosintegradoradam.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import mx.edu.utez.serviciosintegradoradam.controller.dto.PaseoRequestDTO;
import mx.edu.utez.serviciosintegradoradam.controller.dto.PaseoResponseDTO;
import mx.edu.utez.serviciosintegradoradam.service.PaseoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios/{usuarioId}/paseos")
@RequiredArgsConstructor
public class PaseoController {

    private final PaseoService paseoService;

    @GetMapping
    public List<PaseoResponseDTO> listar(@PathVariable Long usuarioId) {
        return paseoService.listar(usuarioId);
    }

    @GetMapping("/{paseoId}")
    public PaseoResponseDTO obtener(@PathVariable Long usuarioId, @PathVariable Long paseoId) {
        return paseoService.obtener(usuarioId, paseoId);
    }

    @PostMapping
    public ResponseEntity<PaseoResponseDTO> crear(@PathVariable Long usuarioId,
                                               @Valid @RequestBody PaseoRequestDTO req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(paseoService.crear(usuarioId, req));
    }
    @DeleteMapping("/{paseoId}")
    public ResponseEntity<Void> eliminar(@PathVariable Long usuarioId, @PathVariable Long paseoId) {
        paseoService.eliminar(usuarioId, paseoId);
        return ResponseEntity.noContent().build();
    }
}