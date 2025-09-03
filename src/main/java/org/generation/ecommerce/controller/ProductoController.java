package org.generation.ecommerce.controller;

import java.util.List;

import org.generation.ecommerce.model.Producto;
import org.generation.ecommerce.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping (path = "/api/productos/") // http://localhost:8080/api/productos/
public class ProductoController {

	private final ProductoService service;
	
	@Autowired
	public ProductoController(ProductoService service) {
		this.service = service;
	}
	
	
	// GET
	@GetMapping
	public List<Producto> getProductos() {
		return service.getProducts();
	} // getProductos
	
	@GetMapping (path = "{prodId}") // http://localhost:8080/api/productos/1
	public Producto getProducto(@PathVariable("prodId") Long id) {
		return service.getProduct(id);
	} // getProducto
	
	// DELETE
	@DeleteMapping (path = "{prodId}") // http://localhost:8080/api/productos/1
	public Producto deleteProducto(@PathVariable("prodId") Long id) {
		return service.deleteProduct(id);
	} // deleteProducto
	
	// POST
	@PostMapping
	public Producto AddProducto(@RequestBody Producto producto) {
		return service.addProduct(producto);
	} // addProducto
	
	// PUT
	@PutMapping (path = "{prodId}") // http://localhost:8080/api/productos/1
	public Producto updateProducto(@PathVariable("prodId") Long id,
		// RequestParam indica que es un parametro
		// (required = false) indica que no es obligatorio
//		@RequestParam(required = false) String nombre, 
//		@RequestParam(required = false) String descripcion,
//		@RequestParam(required = false) String imagen,
//		@RequestParam(required = false) Double precio) {
	    @RequestParam(name = "nombre", required = false) String nombre,
	    @RequestParam(name = "descripcion", required = false) String descripcion,
	    @RequestParam(name = "imagen", required = false) String imagen,
	    @RequestParam(name = "precio", required = false) Double precio) {
		return service.updateProduct(id, nombre, descripcion, imagen, precio);
	} // updateProducto
	
} // class ProductoController
