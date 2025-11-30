package com.sena.segurosVehiculos.repository;

import com.sena.segurosVehiculos.entity.Conductor;
import org.hibernate.type.descriptor.converter.spi.JpaAttributeConverter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

@Repository
public interface ConductorRepository extends JpaRepository<Conductor, Long> {
}
