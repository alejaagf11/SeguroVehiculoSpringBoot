package com.sena.segurosVehiculos.controller;

import com.sena.segurosVehiculos.entity.Conductor;
import com.sena.segurosVehiculos.service.ConductorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/conductor")
public class ConductorController {

    @Autowired
    private ConductorService conductorService;

    @PostMapping("/register")
    public ResponseEntity<?> registerConductor(@RequestBody Conductor conductor){
        Conductor newConductor = conductorService.registerConductor(conductor);
        return ResponseEntity.status(HttpStatus.CREATED).body(newConductor);
    }

    @GetMapping("/list")
    public ResponseEntity <List<Conductor>> listConductor(){
        List<Conductor> conductores = conductorService.listConductor();
        return ResponseEntity.ok(conductores);
    }

    @PutMapping("/update/{conductorId}")
    public ResponseEntity<?> updateConductor(@PathVariable Long conductorId, @RequestBody Conductor conductor){
        try{
            Conductor conductorDB = conductorService.updateConductor(conductorId, conductor);
            return ResponseEntity.ok(conductorDB);

        } catch (Exception exception) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
        }
    }

    @DeleteMapping("delete/{conductorId}")
    public ResponseEntity<?> deleteConductor(@PathVariable Long conductorId){
        try{
            conductorService.deleteConductor(conductorId);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }catch (Exception exception){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception);
        }
    }
}
