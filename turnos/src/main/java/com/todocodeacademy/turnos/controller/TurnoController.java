package com.todocodeacademy.turnos.controller;

import com.todocodeacademy.turnos.dto.TurnoDTO;
import com.todocodeacademy.turnos.model.Turno;
import com.todocodeacademy.turnos.service.ITurnoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("v1/turnos")
public class TurnoController {
    @Autowired
    private ITurnoService iTurnoService;

    @GetMapping
    public ResponseEntity<?> obtenerTurnos(){
        return ResponseEntity.ok(iTurnoService.obtenerTurnos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerTurno(@PathVariable Long id){
        return iTurnoService.obtenerTurno(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarTurno(@PathVariable Long id){
        Optional<Turno> turno = iTurnoService.obtenerTurno(id);
        if(turno.isPresent()){
            iTurnoService.eliminarTurno(id);
            return ResponseEntity.noContent().build();
        }else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> guardarTurno(@RequestBody TurnoDTO turnoDTO){
        return ResponseEntity.ok(iTurnoService.guardarTurno(turnoDTO));
    }
}
