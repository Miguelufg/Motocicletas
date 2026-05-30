package com.motos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.motos.model.Motocicleta;

@Repository
public interface MotocicletaRepository extends JpaRepository<Motocicleta, Long> {

}
