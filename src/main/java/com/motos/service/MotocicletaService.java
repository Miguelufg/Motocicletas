package com.motos.service;

import com.motos.model.Motocicleta;
import com.motos.repository.MotocicletaRepository;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class MotocicletaService {

	
	 private final MotocicletaRepository repository;

	    public MotocicletaService(MotocicletaRepository repository) {
	        this.repository = repository;
	    }

	    public List<Motocicleta> listar() {
	        return repository.findAll();
	    }

	    public Motocicleta guardar(Motocicleta moto) {
	        return repository.save(moto);
	    }

	    public Motocicleta obtener(Long id) {
	        return repository.findById(id).orElse(null);
	    }

	    public void eliminar(Long id) {
	        repository.deleteById(id);
	    }
	
	
	
	
	
}
