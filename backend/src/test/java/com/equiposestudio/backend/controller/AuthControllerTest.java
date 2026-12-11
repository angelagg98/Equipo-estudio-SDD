package com.equiposestudio.backend.controller;

import java.util.UUID;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;

import com.equiposestudio.backend.repository.UsuarioRepository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class AuthControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private UsuarioRepository usuarioRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	private String testEmail;

	@BeforeEach
	void crearCorreoDePrueba() {
		testEmail = "registro-" + UUID.randomUUID() + "@example.com";
	}

	@AfterEach
	void limpiarUsuarioDePrueba() {
		usuarioRepository.findByCorreo(testEmail).ifPresent(usuarioRepository::delete);
	}

	@Test
	void registraUsuarioYGuardaLaContrasenaCifrada() throws Exception {
		mockMvc.perform(post("/api/auth/registro")
						.contentType(MediaType.APPLICATION_JSON)
						.content(registroJson(testEmail, "clave-segura-123")))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.mensaje").value("Registro exitoso"));

		var usuario = usuarioRepository.findByCorreo(testEmail).orElseThrow();
		assertFalse("clave-segura-123".equals(usuario.getContrasenaCifrada()));
		assertTrue(passwordEncoder.matches("clave-segura-123", usuario.getContrasenaCifrada()));
	}

	@Test
	void rechazaUnCorreoQueYaEstaRegistrado() throws Exception {
		String request = registroJson(testEmail, "clave-segura-123");

		mockMvc.perform(post("/api/auth/registro")
						.contentType(MediaType.APPLICATION_JSON)
						.content(request))
				.andExpect(status().isCreated());

		mockMvc.perform(post("/api/auth/registro")
						.contentType(MediaType.APPLICATION_JSON)
						.content(request))
				.andExpect(status().isConflict())
				.andExpect(jsonPath("$.error").value("El correo ya está registrado"));

		assertEquals(1, usuarioRepository.countByCorreo(testEmail));
	}

	@Test
	void rechazaUnaContrasenaConMenosDeOchoCaracteres() throws Exception {
		mockMvc.perform(post("/api/auth/registro")
						.contentType(MediaType.APPLICATION_JSON)
						.content(registroJson(testEmail, "corta")))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.error").value("La contraseña debe tener al menos 8 caracteres"));

		assertFalse(usuarioRepository.existsByCorreo(testEmail));
	}

	@Test
	void healthSigueDisponibleSinSesion() throws Exception {
		mockMvc.perform(get("/api/health"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.status").value("ok"));
	}

	private String registroJson(String correo, String contrasena) {
		return """
				{"nombre":"Ana","correo":"%s","contrasena":"%s"}
				""".formatted(correo, contrasena);
	}
}
