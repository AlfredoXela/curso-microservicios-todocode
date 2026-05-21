package com.todocodeacademy.turnos.service;

import com.todocodeacademy.turnos.dto.TurnoDTO;
import com.todocodeacademy.turnos.model.Paciente;
import com.todocodeacademy.turnos.model.Turno;
import com.todocodeacademy.turnos.repository.ITurnoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@Service
public class TurnoService implements ITurnoService{
    @Autowired
    private ITurnoRepository iTurnoRepository;
    @Autowired
    private RestTemplate apiConsumir;

    @Override
    public List<Turno> obtenerTurnos() {
        return iTurnoRepository.findAll();
    }

    @Override
    public Optional<Turno> obtenerTurno(Long id) {
        return iTurnoRepository.findById(id);
    }

    @Override
    public void eliminarTurno(Long id) {
        iTurnoRepository.deleteById(id);
    }

    @Override
    public Turno guardarTurno(TurnoDTO turnoDTO) {
        Paciente paciente = apiConsumir.getForObject("http://localhost:9001/v1/pacientes/dni/"+turnoDTO.getDni(), Paciente.class);
        Turno turno = new Turno(turnoDTO.getFecha(), turnoDTO.getTratamiento(), paciente.getNombre() + " " + paciente.getApellido());
        return iTurnoRepository.save(turno);
    }
}
