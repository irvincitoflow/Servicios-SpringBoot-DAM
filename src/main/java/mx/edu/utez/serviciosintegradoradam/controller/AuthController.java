package mx.edu.utez.serviciosintegradoradam.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import mx.edu.utez.serviciosintegradoradam.controller.dto.LoginRequestDTO;
import mx.edu.utez.serviciosintegradoradam.controller.dto.RegistroRequestDTO;
import mx.edu.utez.serviciosintegradoradam.controller.dto.UsuarioResponseDTO;
import mx.edu.utez.serviciosintegradoradam.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/registro")
    public ResponseEntity<UsuarioResponseDTO> registro(@Valid @RequestBody RegistroRequestDTO req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.registrar(req));
    }

    @PostMapping("/login")
    public UsuarioResponseDTO login(@Valid @RequestBody LoginRequestDTO req) {
        return authService.login(req);
    }
}