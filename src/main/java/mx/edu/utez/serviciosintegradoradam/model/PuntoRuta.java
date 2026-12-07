package mx.edu.utez.serviciosintegradoradam.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "punto_ruta")
@Getter @Setter @NoArgsConstructor
public class PuntoRuta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "paseo_id")
    private Paseo paseo;

    private int orden;

    private double lat;

    private double lng;
}