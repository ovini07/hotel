package com.vinicius.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vinicius.entities.Quartos;
import com.vinicius.repository.QuartosRepository;

@Service
public class QuartosService {

    private final QuartosRepository quartosRepository;

    @Autowired
    public QuartosService(QuartosRepository quartosRepository) {
        this.quartosRepository = quartosRepository;
    }

    public List<Quartos> buscaTodosQuartos() {
        return quartosRepository.findAll();
    }

    public Quartos buscaQuartoId(Long id) {
        Optional<Quartos> quarto = quartosRepository.findById(id);
        return quarto.orElse(null);
    }

    public Quartos salvaQuarto(Quartos quarto) {
        return quartosRepository.save(quarto);
    }

    public Quartos alterarQuarto(Long id, Quartos alterarQ) {
        Optional<Quartos> existeQuarto = quartosRepository.findById(id);
        if (existeQuarto.isPresent()) {
            alterarQ.setId(id);
            return quartosRepository.save(alterarQ);
        }
        return null;
    }

    public boolean apagarQuarto(Long id) {
        Optional<Quartos> existeQuarto = quartosRepository.findById(id);
        if (existeQuarto.isPresent()) {
            quartosRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
