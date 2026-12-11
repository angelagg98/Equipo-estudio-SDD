package com.equiposestudio.backend.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.equiposestudio.backend.entity.Usuario;
import com.equiposestudio.backend.repository.UsuarioRepository;
import com.equiposestudio.backend.web.RegistroRequest;

@Service
public class RegistroService {

	private final UsuarioRepository usuarioRepository;
	private final PasswordEncoder passwordEncoder;

	public RegistroService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
		this.usuarioRepository = usuarioRepository;
		this.passwordEncoder = passwordEncoder;
	}

	@Transactional
	public void registrar(RegistroRequest request) {
		if (usuarioRepository.existsByCorreo(request.correo())) {
			throw new CorreoYaRegistradoException();
		}

		Usuario usuario = new Usuario(
				request.nombre(),
				request.correo(),
				passwordEncoder.encode(request.contrasena()));
		usuarioRepository.save(usuario);
	}
}
