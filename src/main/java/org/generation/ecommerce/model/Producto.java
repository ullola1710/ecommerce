package org.generation.ecommerce.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

// POJO - Plain Old Java Object
@Entity
@Table(name="productos")
public class Producto {
	@Id // Ayuda a que sea la llave y que sea autoincremental
	@GeneratedValue(strategy = GenerationType.IDENTITY) // IDENTITY ayuda a que sea la llave y que sea autoincremental
	@Column(name="id", unique=true, nullable=false)
	private Long id; // Deben ser la clase wrapper, no tipo de datos primitivos
	@Column(nullable=false)
	private String nombre;
	private String descripcion; 
	private String imagen; 
	@Column(nullable=false)
	private Double precio;
	
	private static long total = 0;
	
	public Producto(String nombre, String descripcion, String imagen, Double precio) {
		super();
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.imagen = imagen;
		this.precio = precio;
//		Producto.total++;
//		this.id = Producto.total;
	} // 1. Constructor

	public Producto() {
//		Producto.total++;
//		this.id = Producto.total;
	} // 1. Constructor vacío

	// 2. Getters and setters
	public Long getId() {
		return id;
	} // getId

	public String getNombre() {
		return nombre;
	} // getNombre

	public void setNombre(String nombre) {
		this.nombre = nombre;
	} // setNombre

	public String getDescripcion() {
		return descripcion;
	} // getDescripcion

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	} // setDescripcion

	public String getImagen() {
		return imagen;
	} // getImagen

	public void setImagen(String imagen) {
		this.imagen = imagen;
	} // setImagen

	public Double getPrecio() {
		return precio;
	} // setImagen

	public void setPrecio(Double precio) {
		this.precio = precio;
	} // setPrecio

	@Override
	public String toString() {
		return "Producto [id=" + id + ", nombre=" + nombre + ", descripcion=" + descripcion + ", imagen=" + imagen
				+ ", precio=" + precio + "]";
	}// 3. toString
	
	
} // class Producto
