package com.todocodeacademy.pacientes.repository;

import com.todocodeacademy.pacientes.model.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IPacienteRepository extends JpaRepository<Paciente, Long> {
    @Query("SELECT p FROM Paciente p WHERE p.dni = :dni")
    Optional<Paciente> obtenerPorDni(String dni);
}
