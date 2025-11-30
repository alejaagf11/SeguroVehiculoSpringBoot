package com.sena.segurosVehiculos.service.implementacion;

import com.sena.segurosVehiculos.entity.Conductor;
import com.sena.segurosVehiculos.entity.Seguro;
import com.sena.segurosVehiculos.entity.Vehiculo;
import com.sena.segurosVehiculos.repository.ConductorRepository;
import com.sena.segurosVehiculos.repository.SeguroRepository;
import com.sena.segurosVehiculos.service.SeguroService;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SeguroServiceImpl implements SeguroService {
    @Autowired
    private SeguroRepository seguroRepository;

    @Override
    public Seguro registerSeguro(Seguro seguro){
        return seguroRepository.save(seguro);
    }

    @Override
    public List<Seguro> listSeguro(){
        return seguroRepository.findAll();
    }

    @SneakyThrows
    @Override
    public Seguro updateSeguro(Long seguroId, Seguro seguro) {
        Seguro seguroExistente = seguroRepository.findById(seguroId)
                .orElseThrow(() -> new Exception("Seguro con ID " + seguroId + " no encontrado"));

        seguroExistente.setSeguroCompañia(seguro.getSeguroCompañia());
        seguroExistente.setSeguroNumPoliza(seguro.getSeguroNumPoliza());
        seguroExistente.setSeguroFechaInicio(seguro.getSeguroFechaInicio());
        seguroExistente.setSeguroFechaVencimiento(seguro.getSeguroFechaVencimiento());
        seguroExistente.setVehiculoId(seguro.getVehiculoId());

        return seguroRepository.save(seguroExistente);


    }

    @SneakyThrows
    @Override
    public void deleteSeguro(Long seguroId) {
        Seguro seguro = seguroRepository.findById(seguroId)
                .orElseThrow(() -> new Exception("Vehículo con ID " + seguroId + " no encontrado"));

        seguroRepository.delete(seguro);
    }

    @Override
    public List<Seguro> getSegurosPorVehiculo(Long vehiculoId){
        return seguroRepository.findByVehiculoIdVehiculoId(vehiculoId);
    }
}
