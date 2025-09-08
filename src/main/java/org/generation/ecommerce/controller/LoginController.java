package org.generation.ecommerce.controller;

import java.util.Calendar;
import java.util.Date;

import org.generation.ecommerce.config.JwtFilter;
import org.generation.ecommerce.dto.Token;
import org.generation.ecommerce.model.Usuario;
import org.generation.ecommerce.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import javax.servlet.ServletException;

@RestController
@RequestMapping(path="/api/login/")
public class LoginController {
	
	private final UsuarioService service;
	
	@Autowired 
	public LoginController(UsuarioService service) {
		this.service = service;
	} // constructor
	
	@PostMapping
	public Token loginUser(@RequestBody Usuario usuario) throws ServletException {
		if(service.validateUser(usuario)) {
			return new Token(generateToken(usuario.getEmail()));
		} // if validateUser
		throw new ServletException("Nombre de usuario o contraseña incorrectos["
				+ usuario.getEmail() + "]");
	} // loginUser
	
	private String generateToken(String email) {
		Calendar calendar = Calendar.getInstance();
//		calendar.add(Calendar.MINUTE, 30); // Daro más real
		calendar.add(Calendar.HOUR, 24); // Daro para Pruebas
		return Jwts.builder().setSubject(email)
				.claim("role", "user")
				.setIssuedAt(new Date())
				.setExpiration(calendar.getTime())
				.signWith(SignatureAlgorithm.HS256, JwtFilter.secret)
				// Con versión 0.11.2 / 0.11.5
//				.signWith(key)
				.compact();
	} // generateToken
	
} // class LoginController
