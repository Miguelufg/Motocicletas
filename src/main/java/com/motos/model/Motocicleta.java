package com.motos.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.*;

@Entity
@Table(name = "motocicletas")
public class Motocicleta {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	 private Long id;
	 private String marca;
	 private String modelo;
	 private int anio;
	 private double precio;
	 
	 
	 public Motocicleta() {}
	 @ManyToOne
	    @JoinColumn(name = "categoria_id")
	 private Categoria categoria;
	 
	 
	 
	 private String imagen;
	 public String getImagen() { return imagen; }
	 public void setImagen(String imagen) { this.imagen = imagen; }
	 
	 
	 
	 public Long getId() {
		 return id;
	 }
	 public void setId(Long id) {
		 this.id = id;
	 }
	 public String getMarca() {
		 return marca;
	 }
	 public void setMarca(String marca) {
		 this.marca = marca;
	 }
	 public String getModelo() {
		 return modelo;
	 }
	 public void setModelo(String modelo) {
		 this.modelo = modelo;
	 }
	 public int getAnio() {
		 return anio;
	 }
	 public void setAnio(int anio) {
		 this.anio = anio;
	 }
	 public double getPrecio() {
		 return precio;
	 }
	 public void setPrecio(double precio) {
		 this.precio = precio;
	 }
	 
	 public Categoria getCategoria() { 
		 return categoria;
     }
	 
	 public void setCategoria(Categoria categoria) {
	    	this.categoria = categoria;
	    	
	 
	 }
	
	
	
}
