package com.todocodeacademy.pacientes.service;

import com.todocodeacademy.pacientes.model.Paciente;
import com.todocodeacademy.pacientes.repository.IPacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PacienteService implements IPacienteService{
    @Autowired
    private IPacienteRepository iPacienteRepository;

    @Override
    public List<Paciente> obtenerPacientes() {
        return iPacienteRepository.findAll();
    }

    @Override
    public Optional<Paciente> obtenerPaciente(Long id) {
        return iPacienteRepository.findById(id);
    }

    @Override
    public Paciente guardarPaciente(Paciente paciente) {
        return iPacienteRepository.save(paciente);
    }

    @Override
    public void eliminarPaciente(Long id) {
        iPacienteRepository.deleteById(id);
    }

    @Override
    public Paciente actualizarPaciente(Long id, Paciente paciente) {
        Paciente pacienteActualizado = iPacienteRepository.findById(id).get();
        pacienteActualizado.setApellido(paciente.getApellido());
        pacienteActualizado.setDni(paciente.getDni());
        pacienteActualizado.setNombre(paciente.getNombre());
        pacienteActualizado.setTelefono(paciente.getTelefono());
        pacienteActualizado.setFechaNacimiento(paciente.getFechaNacimiento());
        return this.guardarPaciente(pacienteActualizado);
    }

    @Override
    public Optional<Paciente> obtenerPacintePorDni(String dni) {
        return iPacienteRepository.obtenerPorDni(dni);
    }
}
