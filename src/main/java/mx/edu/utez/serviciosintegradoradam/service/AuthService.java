package mx.edu.utez.serviciosintegradoradam.service;

import lombok.RequiredArgsConstructor;
import mx.edu.utez.serviciosintegradoradam.controller.dto.LoginRequestDTO;
import mx.edu.utez.serviciosintegradoradam.controller.dto.RegistroRequestDTO;
import mx.edu.utez.serviciosintegradoradam.controller.dto.UsuarioResponseDTO;
import mx.edu.utez.serviciosintegradoradam.exception.ConflictException;
import mx.edu.utez.serviciosintegradoradam.exception.UnauthorizedException;
import mx.edu.utez.serviciosintegradoradam.model.Usuario;
import mx.edu.utez.serviciosintegradoradam.repository.UsuarioRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public UsuarioResponseDTO registrar(RegistroRequestDTO req) {
        String correo = req.getCorreo().trim().toLowerCase();
        if (usuarioRepository.existsByCorreo(correo)) {
            throw new ConflictException("Ya existe una cuenta con ese correo");
        }
        Usuario u = new Usuario();
        u.setNombre(req.getNombre().trim());
        u.setTelefono(req.getTelefono().trim());
        u.setCorreo(correo);
        u.setPassword(encoder.encode(req.getPassword()));
        return toResponse(usuarioRepository.save(u));
    }

    public UsuarioResponseDTO login(LoginRequestDTO req) {
        Usuario u = usuarioRepository.findByCorreo(req.getCorreo().trim().toLowerCase())
                .orElseThrow(() -> new UnauthorizedException("Correo o contraseña incorrectos"));
        if (!encoder.matches(req.getPassword(), u.getPassword())) {
            throw new UnauthorizedException("Correo o contraseña incorrectos");
        }
        return toResponse(u);
    }

    private UsuarioResponseDTO toResponse(Usuario u) {
        return new UsuarioResponseDTO(u.getId(), u.getNombre(), u.getTelefono(), u.getCorreo());
    }
}