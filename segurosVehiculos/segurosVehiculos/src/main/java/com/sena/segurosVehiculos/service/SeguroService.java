package com.sena.segurosVehiculos.service;

import com.sena.segurosVehiculos.entity.Seguro;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface SeguroService {
    Seguro registerSeguro (Seguro seguro);

    List<Seguro> listSeguro();

    Seguro updateSeguro (Long seguroId, Seguro seguro);

    void deleteSeguro (Long seguroId) throws Exception;

    List<Seguro> getSegurosPorVehiculo(Long vehiculoId);

}
