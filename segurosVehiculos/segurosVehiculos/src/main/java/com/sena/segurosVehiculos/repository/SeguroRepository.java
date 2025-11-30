package com.sena.segurosVehiculos.repository;

import com.sena.segurosVehiculos.entity.Seguro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;

@Repository
public interface SeguroRepository extends JpaRepository<Seguro, Long> {

    List<Seguro> findByVehiculoIdVehiculoId(Long vehiculoId);

}
