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

import com.vinicius.entities.Quartos;
import com.vinicius.service.QuartosService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/quartos")
public class QuartosController {

    private final QuartosService quartosService;

    @Autowired
    public QuartosController(QuartosService quartosService) {
        this.quartosService = quartosService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Quartos> buscaQuartoId(@PathVariable Long id) {
        Quartos quarto = quartosService.buscaQuartoId(id);
        if (quarto != null) {
            return ResponseEntity.ok(quarto);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/")
    public ResponseEntity<List<Quartos>> buscaTodosQuartos() {
        List<Quartos> quartos = quartosService.buscaTodosQuartos();
        return ResponseEntity.ok(quartos);
    }

    @PostMapping("/")
    public ResponseEntity<Quartos> salvarQuarto(@RequestBody @Valid Quartos quarto) {
        Quartos salvaQuarto = quartosService.salvaQuarto(quarto);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvaQuarto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Quartos> alteraQuarto(@PathVariable Long id, @RequestBody @Valid Quartos quarto) {
        Quartos alteraQuarto = quartosService.alterarQuarto(id, quarto);
        if (alteraQuarto != null) {
            return ResponseEntity.ok(alteraQuarto);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> apagaQuarto(@PathVariable Long id) {
        boolean apagar = quartosService.apagarQuarto(id);
        if (apagar) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
