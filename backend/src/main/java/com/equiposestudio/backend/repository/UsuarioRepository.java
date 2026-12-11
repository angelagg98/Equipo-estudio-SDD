package com.equiposestudio.backend.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.equiposestudio.backend.entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

	boolean existsByCorreo(String correo);

	long countByCorreo(String correo);

	Optional<Usuario> findByCorreo(String correo);
}
