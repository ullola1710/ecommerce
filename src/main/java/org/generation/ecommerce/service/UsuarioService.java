package org.generation.ecommerce.service;

import java.util.List;
import java.util.Optional;

import org.generation.ecommerce.dto.ChangePassword;
import org.generation.ecommerce.model.Usuario;
import org.generation.ecommerce.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

	private final UsuarioRepository repository;
	
	@Autowired
	private PasswordEncoder encoder;
	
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
		Optional <Usuario> u = repository.findByEmail(usuario.getEmail());
		if(u.isEmpty()) {
			usuario.setPassword(encoder.encode(usuario.getPassword()));
			return repository.save(usuario);
		} else {
			usuario = null; 
		} // if
		return usuario;
	} // addUsuario


	public Usuario updateUsuario(Long id, ChangePassword changePassword) {
		Usuario user = null;
		if(repository.existsById(id)) {
			user = repository.findById(id).get();
//			if(user.getPassword().equals(changePassword.getPassword())) {
			if(encoder.matches(changePassword.getPassword(), user.getPassword())) {
				user.setPassword(encoder.encode(changePassword.getNpassword()));
				return repository.save(user);
			} else {
				user = null;
			} // equals
		} // if exists
		return user;
	} // updateUsuario


	public boolean validateUser(Usuario usuario) {
		Optional<Usuario> user = repository.findByEmail(usuario.getEmail());
		if(user.isPresent()) {
			Usuario tmpUser = user.get();
			if(encoder.matches(usuario.getPassword(), tmpUser.getPassword())) {
				return true;
			} // if matches
		} // isPresent
		return false;
	} // vallidateuser

} // class UsuarioService
