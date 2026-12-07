package mx.edu.utez.serviciosintegradoradam.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "paseo")
@Getter @Setter @NoArgsConstructor
public class Paseo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "mascota_id")
    private Mascota mascota;

    @Column(name = "distancia_metros")
    private double distanciaMetros;

    @Column(name = "duracion_segundos")
    private long duracionSegundos;

    // milisegundos desde 1970, igual que en la app
    private long fecha;

    @OneToMany(mappedBy = "paseo", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("orden ASC")
    private List<PuntoRuta> ruta = new ArrayList<>();
}