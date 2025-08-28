package com.vinicius.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vinicius.entities.Reservas;
import com.vinicius.service.ReservasService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/reservas")
public class ReservasController {

    private final ReservasService reservasService;

    @Autowired
    public ReservasController(ReservasService reservasService) {
        this.reservasService = reservasService;
    }

    // Buscar reserva por ID
    @GetMapping("/{id}")
    public ResponseEntity<Reservas> buscaReservaId(@PathVariable Long id) {
        Reservas reserva = reservasService.buscaReservaId(id);
        if (reserva != null) {
            return ResponseEntity.ok(reserva);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Buscar todas as reservas
    @GetMapping("/")
    public ResponseEntity<List<Reservas>> buscaTodasReservas() {
        List<Reservas> reservas = reservasService.buscaTodasReservas();
        return ResponseEntity.ok(reservas);
    }

    // Criar uma nova reserva
    @PostMapping("/")
    public ResponseEntity<Reservas> salvarReserva(@RequestBody @Valid Reservas reserva) {
        Reservas salvaReserva = reservasService.salvaReserva(reserva);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvaReserva);
    }

    // Alterar uma reserva existente
    @PutMapping("/{id}")
    public ResponseEntity<Reservas> alteraReserva(@PathVariable Long id, @RequestBody @Valid Reservas reserva) {
        Reservas alteraReserva = reservasService.alterarReserva(id, reserva);
        if (alteraReserva != null) {
            return ResponseEntity.ok(alteraReserva);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Apagar uma reserva
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> apagaReserva(@PathVariable Long id) {
        boolean apagar = reservasService.apagarReserva(id);
        if (apagar) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
