package com.blue.apartamentos.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.blue.apartamentos.models.ReseñasModel;

@Repository
public interface IReseñasRepository extends JpaRepository<ReseñasModel, Long> {
    // aqui no lleva codigo
}
