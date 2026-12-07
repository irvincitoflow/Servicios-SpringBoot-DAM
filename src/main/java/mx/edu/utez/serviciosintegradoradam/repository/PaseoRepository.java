package mx.edu.utez.serviciosintegradoradam.repository;

import mx.edu.utez.serviciosintegradoradam.model.Paseo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PaseoRepository extends JpaRepository<Paseo, Long> {
    List<Paseo> findByMascota_Usuario_IdOrderByFechaDesc(Long usuarioId);
    Optional<Paseo> findByIdAndMascota_Usuario_Id(Long id, Long usuarioId);
}