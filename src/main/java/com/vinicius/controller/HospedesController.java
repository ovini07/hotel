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

import com.vinicius.entities.Hospedes;
import com.vinicius.service.HospedesService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/hospedes")
public class HospedesController {

    private final HospedesService hospedesService;

    @Autowired
    public HospedesController(HospedesService hospedesService) {
        this.hospedesService = hospedesService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Hospedes> buscaHospedeId(@PathVariable Long id) {
        Hospedes hospede = hospedesService.buscaHospedesId(id);
        if (hospede != null) {
            return ResponseEntity.ok(hospede);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/")
    public ResponseEntity<List<Hospedes>> buscaTodosHospedes() {
        List<Hospedes> hospedes = hospedesService.buscaTodosHospedes();
        return ResponseEntity.ok(hospedes);
    }

    @PostMapping("/")
    public ResponseEntity<Hospedes> salvarHospede(@RequestBody @Valid Hospedes hospede) {
        Hospedes salvaHospede = hospedesService.salvaHospedes(hospede);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvaHospede);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Hospedes> alteraHospede(@PathVariable Long id, @RequestBody @Valid Hospedes hospede) {
        Hospedes alteraHospede = hospedesService.alterarHospedes(id, hospede);
        if (alteraHospede != null) {
            return ResponseEntity.ok(alteraHospede);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> apagaHospede(@PathVariable Long id) {
        boolean apagar = hospedesService.apagarHospedes(id);
        if (apagar) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
