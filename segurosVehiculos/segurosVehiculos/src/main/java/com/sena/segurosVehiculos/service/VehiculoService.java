package com.sena.segurosVehiculos.service;

import com.sena.segurosVehiculos.entity.Vehiculo;
import org.springframework.stereotype.Service;

import java.util.List;


public interface VehiculoService {
    Vehiculo registerVehiculo (Vehiculo vehiculo );

    List<Vehiculo> listVehiculos();

    Vehiculo updateVehiculo ( Long vehiculoId, Vehiculo vehiculo) throws Exception;

    void deleteVehiculo (Long vehiculoId) throws Exception;
}
