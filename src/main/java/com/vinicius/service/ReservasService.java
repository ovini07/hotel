package com.vinicius.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vinicius.entities.Reservas;
import com.vinicius.repository.ReservasRepository;

@Service
public class ReservasService {

    private final ReservasRepository reservasRepository;

    @Autowired
    public ReservasService(ReservasRepository reservasRepository) {
        this.reservasRepository = reservasRepository;
    }

    public List<Reservas> buscaTodasReservas() {
        return reservasRepository.findAll();
    }

    public Reservas buscaReservaId(Long id) {
        Optional<Reservas> reserva = reservasRepository.findById(id);
        return reserva.orElse(null);
    }

    public Reservas salvaReserva(Reservas reserva) {
        return reservasRepository.save(reserva);
    }

    public Reservas alterarReserva(Long id, Reservas alterarR) {
        Optional<Reservas> existeReserva = reservasRepository.findById(id);
        if (existeReserva.isPresent()) {
            alterarR.setId(id);
            return reservasRepository.save(alterarR);
        }
        return null;
    }

    public boolean apagarReserva(Long id) {
        Optional<Reservas> existeReserva = reservasRepository.findById(id);
        if (existeReserva.isPresent()) {
            reservasRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
