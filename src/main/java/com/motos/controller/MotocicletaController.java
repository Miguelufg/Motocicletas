package com.motos.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.motos.model.Motocicleta;
import com.motos.service.CategoriaService;
import com.motos.service.MotocicletaService;

import java.util.List;

@Controller
@RequestMapping("/motocicletas")
public class MotocicletaController {

	 private final  MotocicletaService service;
	    private final  CategoriaService categoriaService;

	    public MotocicletaController(MotocicletaService service, CategoriaService categoriaService) {
	        this.service = service;
	        this.categoriaService = categoriaService;
	    }

	    @GetMapping
	    public String listar(Model model) {
	        model.addAttribute("motocicletas", service.listar());
	        return "listMotos"; // nombre del archivo HTML en /templates
	    }

	    @GetMapping("/nueva")
	    public String nuevaMoto(Model model) {
	        model.addAttribute("moto", new Motocicleta());
	        model.addAttribute("categorias", categoriaService.listar());
	        return "formMoto";
	    }

	    @GetMapping("/editar/{id}")
	    public String editarMoto(@PathVariable Long id, Model model) {
	        model.addAttribute("moto", service.obtener(id));
	        model.addAttribute("categorias", categoriaService.listar());
	        
	        
	        return "formMoto";
	    }

	    @PostMapping("/guardar")
	    public String guardar(@ModelAttribute Motocicleta moto) {
	        service.guardar(moto);
	        return "redirect:/motocicletas";
	    }

	    @GetMapping("/eliminar/{id}")
	    public String eliminar(@PathVariable Long id) {
	        service.eliminar(id);
	        return "redirect:/motocicletas";
	    }
	
	
	
}
