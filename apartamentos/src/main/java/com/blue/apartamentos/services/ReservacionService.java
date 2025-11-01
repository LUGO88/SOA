package com.blue.apartamentos.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.blue.apartamentos.models.ReservacionModel;
import com.blue.apartamentos.repositories.IReservacionRepository;

@Service
public class ReservacionService {

    @Autowired
    private IReservacionRepository reservacionRepository;

    public List<ReservacionModel> getAllReservaciones() {
        return reservacionRepository.findAll();
    }

    public Optional<ReservacionModel> getReservacionById(Long id) {
        return reservacionRepository.findById(id);
    }

    public ReservacionModel saveReservacion(ReservacionModel reservacion) {
        return reservacionRepository.save(reservacion);
    }

    public void deleteReservacion(Long id) {
        reservacionRepository.deleteById(id);
    }
}
