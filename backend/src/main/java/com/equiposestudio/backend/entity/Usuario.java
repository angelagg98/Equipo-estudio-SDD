package com.equiposestudio.backend.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "usuarios")
public class Usuario {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, length = 100)
	private String nombre;

	@Column(nullable = false, unique = true, length = 255)
	private String correo;

	@Column(name = "contrasena_cifrada", nullable = false, length = 255)
	private String contrasenaCifrada;

	@Column(name = "fecha_creacion", insertable = false, updatable = false)
	private LocalDateTime fechaCreacion;

	protected Usuario() {
	}

	public Usuario(String nombre, String correo, String contrasenaCifrada) {
		this.nombre = nombre;
		this.correo = correo;
		this.contrasenaCifrada = contrasenaCifrada;
	}

	public Long getId() {
		return id;
	}

	public String getNombre() {
		return nombre;
	}

	public String getCorreo() {
		return correo;
	}

	public String getContrasenaCifrada() {
		return contrasenaCifrada;
	}
}
