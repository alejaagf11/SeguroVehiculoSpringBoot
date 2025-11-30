package com.sena.segurosVehiculos.service;

import com.sena.segurosVehiculos.entity.Conductor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ConductorService {
    Conductor registerConductor (Conductor conductor);

    List<Conductor> listConductor();

    Conductor updateConductor(Long conductorId, Conductor conductor);

    void deleteConductor (Long conductorId) throws Exception;
}
