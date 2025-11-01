package com.blue.apartamentos.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.blue.apartamentos.models.PagosModel;

@Repository
public interface IPagosRepository extends JpaRepository<PagosModel, Long> {
    // aqui no lleva codigo
}
