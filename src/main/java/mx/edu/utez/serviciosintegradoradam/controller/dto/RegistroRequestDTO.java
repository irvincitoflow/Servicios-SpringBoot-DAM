package mx.edu.utez.serviciosintegradoradam.controller.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegistroRequestDTO {

    @NotBlank(message = "El nombre no puede estar vacio")
    private String nombre;

    @NotBlank(message = "El telefono no puede estar vacio")
    private String telefono;

    @NotBlank(message = "El correo no puede estar vacio")
    @Email(message = "El correo no es valido")
    private String correo;

    @NotBlank(message = "La contrasena no puede estar vacia")
    @Size(min = 6, message = "La contrasena debe tener al menos 6 caracteres")
    private String password;
}