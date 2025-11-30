package com.sena.segurosVehiculos.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Vehiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "vehiculo_id")
    private Long vehiculoId;

    @Column(name = "vehiculo_placa", nullable = false, unique = true)
    private String vehiculoPlaca;

    @Column(name = "vehiculo_marca", nullable = false)
    private String vehiculoMarca;

    @Column(name = "vehiculo_modelo", nullable = false)
    private String vehiculoModelo;

    @Column(name = "vehiculo_year", nullable = false)
    private Integer vehiculoYear;

    @Column(name = "vehiculo_color", nullable = false)
    private String vehiculoColor;

    @OneToOne
    @JoinColumn( name = "conductor_id", referencedColumnName = "conductor_id")
    private Conductor conductorId;

}
