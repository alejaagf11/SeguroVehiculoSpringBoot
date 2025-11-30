package com.sena.segurosVehiculos.controller;

import com.sena.segurosVehiculos.entity.Vehiculo;
import com.sena.segurosVehiculos.service.VehiculoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("/api/vehiculos")
public class VehiculoController {

    @Autowired
    private VehiculoService vehiculoService;

    @PostMapping("/register")
    public ResponseEntity<?> registerVehiculo(@RequestBody Vehiculo vehiculo){
        Vehiculo newVehiculo = vehiculoService.registerVehiculo(vehiculo);
        return ResponseEntity.status(HttpStatus.CREATED).body(newVehiculo);
    }

    @GetMapping("/list")
    public ResponseEntity<List<Vehiculo>> listVehiculos(){
        List<Vehiculo> vehiculos = vehiculoService.listVehiculos();
        return ResponseEntity.ok(vehiculos);
    }

    @PutMapping("/update/{vehiculoId}")
    public ResponseEntity<?> updateVehiculo(@PathVariable Long vehiculoId, @RequestBody Vehiculo vehiculo){
        try {
            Vehiculo vehiculoDB = vehiculoService.updateVehiculo(vehiculoId, vehiculo);
            return ResponseEntity.ok(vehiculoDB);

        } catch (Exception exception){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
        }
    }


    @DeleteMapping("delete/{vehiculoId}")
    public ResponseEntity<?> deleteVehiculo(@PathVariable Long vehiculoId){
        try {
            vehiculoService.deleteVehiculo(vehiculoId);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }catch (Exception exception){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
        }
    }

}
