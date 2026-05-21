package com.todocodeacademy.pacientes.controller;

import com.todocodeacademy.pacientes.model.Paciente;
import com.todocodeacademy.pacientes.service.IPacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("v1/pacientes")
public class PacienteController {
    @Autowired
    private IPacienteService iPacienteService;

    @GetMapping
    public ResponseEntity<?> obtenerPacientes(){
        return ResponseEntity.ok(iPacienteService.obtenerPacientes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPaciente(@PathVariable Long id){
        return iPacienteService.obtenerPaciente(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> guardarPaciente(@RequestBody Paciente paciente){
        return ResponseEntity.status(HttpStatus.CREATED).body(iPacienteService.guardarPaciente(paciente));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarPaciente(@PathVariable Long id){
        Optional<Paciente> paciente = iPacienteService.obtenerPaciente(id);
        if(paciente.isPresent()){
            iPacienteService.eliminarPaciente(id);
            return ResponseEntity.noContent().build();
        }else{
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarPaciente(@RequestBody Paciente paciente, @PathVariable Long id){
        Optional<Paciente> optionalPaciente = iPacienteService.obtenerPaciente(id);
        if(optionalPaciente.isPresent()){
            return ResponseEntity.ok(iPacienteService.actualizarPaciente(id, paciente));
        }else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/dni/{dni}")
    public ResponseEntity<?> obtenerPacientePorDni(@PathVariable String dni){
        return iPacienteService.obtenerPacintePorDni(dni).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
}
