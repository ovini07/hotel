package com.vinicius.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vinicius.entities.Hospedes;
import com.vinicius.repository.HospedesRepository;

@Service
public class HospedesService {
private final HospedesRepository hospedeRepository;

@Autowired
public HospedesService(HospedesRepository hospedesRepository) {
this.hospedeRepository = hospedesRepository;
}

public List<Hospedes> buscaTodosHospedes() {
return hospedeRepository.findAll();
}

public Hospedes buscaHospedesId(Long id) {
Optional<Hospedes> hospedes = hospedeRepository.findById(id);
return hospedes.orElse(null);
}

public Hospedes salvaHospedes(Hospedes hospedes) {
return hospedeRepository.save(hospedes);
}

public Hospedes alterarHospedes(Long id, Hospedes alterarH) {
Optional<Hospedes> existeHospede = hospedeRepository.findById(id);
if (existeHospede.isPresent()) {
alterarH.setId(id);
return hospedeRepository.save(alterarH);
}
return null;
}

public boolean apagarHospedes(Long id) {
Optional<Hospedes> existeHospedes = hospedeRepository.findById(id);
if (existeHospedes.isPresent()) {
	hospedeRepository.deleteById(id);
return true;
}
return false;
}

}
