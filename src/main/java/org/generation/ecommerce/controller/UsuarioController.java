package org.generation.ecommerce.controller;

import java.util.List;

import org.generation.ecommerce.model.Usuario;
import org.generation.ecommerce.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path="/api/usuarios/")
public class UsuarioController {

	private final UsuarioService service;
	
	@Autowired
	public UsuarioController(UsuarioService service) {
		this.service = service;
	}// Constructor
	
	// GET
	@GetMapping
	public List<Usuario> getUsuarios(){
		return service.getUsuarios();
	} // getUsuarios
	
	// GET ID
	@GetMapping(path = "{usuarioId}")
	public Usuario getUsuario(@PathVariable("usuarioId") Long id) {
		return service.getUsuario(id);
	}
	
	// DELETE
	@DeleteMapping(path = "{usuarioId}")
	public Usuario deleteUsuario(@PathVariable("usuarioId") Long id) {
		return service.deleteUsuario(id);
	}
	
	// POST
	@PostMapping
	public Usuario addUsuario(@RequestBody Usuario usuario) {
		return service.addUsuario(usuario);
	}
	
}
