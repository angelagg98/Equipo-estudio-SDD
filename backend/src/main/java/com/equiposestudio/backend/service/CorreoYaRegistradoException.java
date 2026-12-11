package com.equiposestudio.backend.service;

public class CorreoYaRegistradoException extends RuntimeException {

	public CorreoYaRegistradoException() {
		super("El correo ya está registrado");
	}
}
