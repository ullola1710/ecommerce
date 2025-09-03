package org.generation.ecommerce.service;

import java.util.List;
import java.util.Optional;

import org.generation.ecommerce.model.Usuario;
import org.generation.ecommerce.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

	private final UsuarioRepository repository;
	
	@Autowired
	public UsuarioService(UsuarioRepository repository) {
		this.repository = repository;
	} // Constructor

	
	// Métodos
	public List<Usuario> getUsuarios() {
		return repository.findAll();
	}// getUsuarios


	public Usuario getUsuario(Long id) {
		return repository.findById(id).orElseThrow(
				() -> new IllegalArgumentException("El usuario no existe")
			);
	} // getUsuario


	public Usuario deleteUsuario(Long id) {
		Usuario tmpUsuario = null;
		if(repository.existsById(id)) {
			tmpUsuario = repository.findById(id).get();
			repository.deleteById(id);
		} // if
		return tmpUsuario;
	} // deleteUsuario
	
	public Usuario addUsuario(Usuario usuario) {
		Optional <Usuario> u = repository.findByName(usuario.getName());
		if(u.isEmpty()) {
			repository.save(usuario);
		} else {
			usuario = null; 
		} // if
		return usuario;
	} // addUsuario

}
