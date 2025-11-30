package com.sena.segurosVehiculos.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Conductor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "conductor_id")
    private Long conductorId;

    @Column(name = "conductor_nombre", nullable = false)
    private String conductorVehiculo;

    @Column(name = "conductor_licencia", nullable = false)
    private String conductorLicencia;

    @Column(name = "conductor_telefono", nullable = false)
    private String conductorTelefono;

    @Column(name = "conductor_direccion", nullable = false)
    private String conductorDireccion;

    @Column(name = "conductor_activo", nullable = false)
    private Boolean conductorActivo;

}
