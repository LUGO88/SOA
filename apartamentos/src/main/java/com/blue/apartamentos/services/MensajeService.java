package com.blue.apartamentos.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.blue.apartamentos.models.MensajeModel;
import com.blue.apartamentos.repositories.IMensajeRepository;

@Service
public class MensajeService {

    @Autowired
    private IMensajeRepository mensajeRepository;

    public List<MensajeModel> getAllMensajes() {
        return mensajeRepository.findAll();
    }

    public Optional<MensajeModel> getMensajeById(Long id) {
        return mensajeRepository.findById(id);
    }

    public MensajeModel saveMensaje(MensajeModel mensaje) {
        return mensajeRepository.save(mensaje);
    }

    public void deleteMensaje(Long id) {
        mensajeRepository.deleteById(id);
    }
}
