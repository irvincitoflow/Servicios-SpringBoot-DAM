package mx.edu.utez.serviciosintegradoradam.controller.dto;

import jakarta.validation.constraints.NotBlank;

import lombok.Data;

@Data
public class LoginRequestDTO {

    @NotBlank(message = "El correo no puede estar vacio")
    private String correo;

    @NotBlank(message = "La contrasena no puede estar vacia")
    private String password;
}
