package com.todocodeacademy.turnos.service;

import com.todocodeacademy.turnos.dto.TurnoDTO;
import com.todocodeacademy.turnos.model.Turno;

import java.util.List;
import java.util.Optional;

public interface ITurnoService {
    public List<Turno> obtenerTurnos();
    public Optional<Turno> obtenerTurno(Long id);
    public void eliminarTurno(Long id);
    public Turno guardarTurno(TurnoDTO turnoDTO);
}