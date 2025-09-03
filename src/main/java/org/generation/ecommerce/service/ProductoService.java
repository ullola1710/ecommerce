package org.generation.ecommerce.service;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

import org.generation.ecommerce.model.Producto;
import org.generation.ecommerce.repository.ProductosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductoService {

// ---------------------------- Esto sin conexión a la base de datos ----------------------------
//	private final ArrayList<Producto> lista = new ArrayList<Producto>();
//	
//	@Autowired
//	public ProductoService() {
//		lista.add(new Producto("Cuaderno Profesional Norma / Cuadro grande / 200 hojas","Cuaderno profesional cuadro grande / Cubiertas estándar / Espiral doble","norma1.gif", 95.50));
//		lista.add(new Producto("Set de Marcadores para Pizarrón Azor Magistral Clásico","Marcadores para pizarrón blanco / Tinta a base de alcohol / Alta intensidad / Punta de cincel de 6mm / Barril de plástico","87808.jpeg", 139.0));
//		lista.add(new Producto("Cuaderno Profesional Norma Raya 100 hojas","Cuaderno profesional / Cubiertas estándar / Espiral doble 100 hojas","73828.gif",49.90 ));
//		lista.add(new Producto("Plumas Bic Cristal Dura Más","Plumas Bic Cristal Dura Más / Punto mediano / Tinta negra / 12 piezas","515ftw-2.jpg", 49.80));
//	
//	// Métodos
//	public List<Producto> getProducts(){
//		return lista;
//	} // getProducts
//	
//	public Producto getProduct(Long id) {
//		Producto tmpProd = null; 
//		for (Producto prod : lista) {
//			if(prod.getId() == id) {
//				tmpProd = prod;
//				break;
//			} // if
//		} // foreach
//		return tmpProd;
//	} // getProducto
//	
//	public Producto deleteProduct(Long id) {
//		Producto tmpProd = null; 
//		for (Producto prod : lista) {
//			if(prod.getId() == id) {
//				tmpProd = prod;
//				lista.remove(prod);
//				break;
//			} // if
//		} // foreach
//		return tmpProd;
//	} // deleteProduct
//
//	public Producto addProduct(Producto producto) {
//		lista.add(producto);
//		return producto;
//	} // addProduct
//
//	public Producto updateProduct(Long id, String nombre, String descripcion, String imagen, Double precio) {
//		Producto tmpProd = null; 
//		for (Producto prod : lista) {
//			if(prod.getId() == id) {
//				if(nombre != null) prod.setNombre(nombre);
//				if(descripcion != null) prod.setDescripcion(descripcion);
//				if(imagen != null) prod.setImagen(imagen);
//				if(precio != null) prod.setPrecio(precio);
//				tmpProd = prod;
//				break;
//			} // if
//		} // foreach
//		return tmpProd;
//	} // updateProduct
// ---------------------------- Esto sin conexión a la base de datos ----------------------------		
		
	
	
// ---------------------------- Esto CON conexión a la base de datos ----------------------------		
	private final ProductosRepository repository;
	@Autowired
	public ProductoService(ProductosRepository repository) {
		this.repository = repository;
	} // Constructor	
	
	// Métodos
	public List<Producto> getProducts(){
		return repository.findAll();
	} // getProducts

	public Producto getProduct(Long id) {
		return repository.findById(id).orElseThrow(
				() -> new IllegalArgumentException("El producto con el id["
						+ id + "] no existe")
				);
	} // getProducto

	public Producto deleteProduct(Long id) {
		Producto tmpProd = null; 
		if (repository.existsById(id)) {
			tmpProd = repository.findById(id).get();
			repository.deleteById(id);

		} // if
		return tmpProd;
	} // deleteProduct

	public Producto addProduct(Producto producto) {
		Optional<Producto> prod = repository.findByNombre(producto.getNombre());
		if(prod.isEmpty()) {
			repository.save(producto);
		} else {
			producto = null;
		}
		return producto;
	} // addProduct

	public Producto updateProduct(Long id, String nombre, String descripcion, String imagen, Double precio) {
		Producto tmpProd = null; 
			if (repository.existsById(id)) {
				Producto prod = repository.findById(id).get();
				if(nombre != null) prod.setNombre(nombre);
				if(descripcion != null) prod.setDescripcion(descripcion);
				if(imagen != null) prod.setImagen(imagen);
				if(precio != null) prod.setPrecio(precio);
				repository.save(prod);
				tmpProd = prod;
			} // if
		return tmpProd;
	} // updateProduct

// ---------------------------- Esto CON conexión a la base de datos ----------------------------
	
} // class ProductoService
