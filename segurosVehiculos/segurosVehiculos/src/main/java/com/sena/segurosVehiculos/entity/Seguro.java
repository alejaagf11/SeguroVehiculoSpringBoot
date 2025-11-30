package com.sena.segurosVehiculos.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Seguro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "seguro_id")
    private Long seguroId;

    @Column(name = "seguro_compañia", nullable = false)
    private String seguroCompañia;

    @Column(name = "seguro_numPoliza", nullable = false)
    private String seguroNumPoliza;

    @Column(name = "seguro_fechaInicio", nullable = false)
    private String seguroFechaInicio;

    @Column(name = "seguro_fechaVencimiento", nullable = false)
    private String seguroFechaVencimiento;

    @ManyToOne
    @JoinColumn( name = "vehiculoId", referencedColumnName = "vehiculo_id")
    private Vehiculo vehiculoId;
}
