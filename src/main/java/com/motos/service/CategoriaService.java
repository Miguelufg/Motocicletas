package com.motos.service;

import com.motos.model.Categoria;
import com.motos.repository.CategoriaRepository;
import java.util.List;

import org.springframework.stereotype.Service;



@Service
public class CategoriaService {

	 private final CategoriaRepository repository;

	    public CategoriaService(CategoriaRepository repository) {
	        this.repository = repository;
	    }

	    public List<Categoria> listar() {
	        return repository.findAll();
	    }

	    public Categoria guardar(Categoria categoria) {
	        return repository.save(categoria);
	    }

	    public Categoria obtener(Long id) {
	        return repository.findById(id).orElse(null);
	    }

	    public void eliminar(Long id) {
	        repository.deleteById(id);
	    }
	
	
	
	
	
	
	
}
