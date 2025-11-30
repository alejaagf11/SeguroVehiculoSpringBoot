package com.sena.segurosVehiculos.service.implementacion;

import com.sena.segurosVehiculos.entity.Conductor;
import com.sena.segurosVehiculos.entity.Vehiculo;
import com.sena.segurosVehiculos.repository.ConductorRepository;
import com.sena.segurosVehiculos.service.ConductorService;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConductorServiceImpl implements ConductorService {

    @Autowired
    private ConductorRepository conductorRepository;

    @Override
    public Conductor registerConductor(Conductor conductor) {
        return conductorRepository.save(conductor);
    }

    @Override
    public List<Conductor> listConductor() {
        return conductorRepository.findAll();
    }

    @SneakyThrows
    @Override
    public Conductor updateConductor(Long conductorId, Conductor conductor) {
        Conductor conductorExistente = conductorRepository.findById(conductorId)
                .orElseThrow(() -> new Exception("Conductor con ID " + conductorId + " no encontrado"));

        conductorExistente.setConductorVehiculo(conductor.getConductorVehiculo());
        conductorExistente.setConductorLicencia(conductor.getConductorLicencia());
        conductorExistente.setConductorTelefono(conductor.getConductorTelefono());
        conductorExistente.setConductorDireccion(conductor.getConductorDireccion());
        conductorExistente.setConductorActivo(conductor.getConductorActivo());

        return conductorRepository.save(conductorExistente);


    }

    @SneakyThrows
    @Override
    public void deleteConductor(Long conductorId) {
        Conductor conductor = conductorRepository.findById(conductorId)
                .orElseThrow(() -> new Exception("Conductor con ID " +conductorId + " no encontrado"));

        conductorRepository.delete(conductor);
    }
}