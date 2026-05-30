package com.motos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.motos.model.Categoria;


public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

}
