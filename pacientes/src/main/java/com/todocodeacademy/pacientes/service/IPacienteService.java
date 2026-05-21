package com.todocodeacademy.pacientes.service;

import com.todocodeacademy.pacientes.model.Paciente;

import java.util.List;
import java.util.Optional;

public interface IPacienteService {
    public List<Paciente> obtenerPacientes();
    public Optional<Paciente> obtenerPaciente(Long id);
    public Paciente guardarPaciente(Paciente paciente);
    public void eliminarPaciente(Long id);
    public Paciente actualizarPaciente(Long id, Paciente paciente);
    public Optional<Paciente> obtenerPacintePorDni(String dni);
}
