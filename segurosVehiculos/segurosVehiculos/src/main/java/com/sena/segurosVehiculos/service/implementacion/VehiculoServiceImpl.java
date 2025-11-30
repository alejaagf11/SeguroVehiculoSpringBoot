package com.sena.segurosVehiculos.service.implementacion;

import com.sena.segurosVehiculos.entity.Vehiculo;
import com.sena.segurosVehiculos.repository.VehiculoRepository;
import com.sena.segurosVehiculos.service.VehiculoService;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehiculoServiceImpl implements VehiculoService {

    @Autowired
    private VehiculoRepository vehiculoRepository;

    @Override
    public Vehiculo registerVehiculo(Vehiculo vehiculo) {
        return vehiculoRepository.save(vehiculo);
    }

    @Override
    public List<Vehiculo> listVehiculos() {
        return vehiculoRepository.findAll();
    }

    @SneakyThrows
    @Override
    public Vehiculo updateVehiculo(Long vehiculoId, Vehiculo vehiculo) {
        Vehiculo vehiculoExistente = vehiculoRepository.findById(vehiculoId)
                .orElseThrow(() -> new Exception("Vehículo con ID " + vehiculoId + " no encontrado"));

        vehiculoExistente.setVehiculoPlaca(vehiculo.getVehiculoPlaca());
        vehiculoExistente.setVehiculoMarca(vehiculo.getVehiculoMarca());
        vehiculoExistente.setVehiculoModelo(vehiculo.getVehiculoModelo());
        vehiculoExistente.setVehiculoYear(vehiculo.getVehiculoYear());
        vehiculoExistente.setVehiculoColor(vehiculo.getVehiculoColor());

        return vehiculoRepository.save(vehiculoExistente);
    }

    @SneakyThrows
    @Override
    public void deleteVehiculo(Long vehiculoId) {
        Vehiculo vehiculo = vehiculoRepository.findById(vehiculoId)
                .orElseThrow(() -> new Exception("Vehículo con ID " + vehiculoId + " no encontrado"));

        vehiculoRepository.delete(vehiculo);
    }
}
