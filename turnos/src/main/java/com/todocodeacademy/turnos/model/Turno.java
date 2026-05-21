package com.todocodeacademy.turnos.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Turno {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Temporal(TemporalType.DATE)
    private LocalDate fecha;
    private String tratamiento;
    private String nombreCompletoPaciente;

    public Turno(LocalDate fecha, String tratamiento, String nombreCompletoPaciente) {
        this.fecha = fecha;
        this.tratamiento = tratamiento;
        this.nombreCompletoPaciente = nombreCompletoPaciente;
    }
}
