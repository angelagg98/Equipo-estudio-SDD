package com.equiposestudio.backend.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.equiposestudio.backend.service.RegistroService;
import com.equiposestudio.backend.web.RegistroRequest;
import com.equiposestudio.backend.web.RegistroResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {

	private final RegistroService registroService;

	public AuthController(RegistroService registroService) {
		this.registroService = registroService;
	}

	@PostMapping("/registro")
	public ResponseEntity<RegistroResponse> registrar(@Valid @RequestBody RegistroRequest request) {
		registroService.registrar(request);
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(new RegistroResponse("Registro exitoso"));
	}
}
