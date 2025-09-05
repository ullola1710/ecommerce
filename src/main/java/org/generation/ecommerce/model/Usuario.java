package org.generation.ecommerce.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

//POJO -> Entidad
@Entity
@Table(name="usuarios")
public class Usuario {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id", unique=true, nullable=false)
	private Long id;
	@Column(nullable=false)
	private String email;
	@Column(nullable=false)
	private String password;
	
	private static long total = 0;

	public Usuario(String email, String password) {
		super();
		this.email = email;
		this.password = password;
	} // 1. Constructor
	
	public Usuario() {
	} // 1. Constructor vacío

	// 2. Getters and setters
	public Long getId() {
		return id;
	} // getId

	public String getEmail() {
		return email;
	} // getEmail

	public String getPassword() {
		return password;
	} // getPassword
	
	public void setPassword(String password) {
		this.password = password;
	} // setPassword

	@Override
	public String toString() {
		return "Usuario [id=" + id + ", email=" + email + ", password=" + password + "]";
	} // 3. toString 

	
	
	// UsuariosController -> GET, GET, POST, DELETE
	// UsuariosService
	// Usuarios Repository
} // class Usuario
