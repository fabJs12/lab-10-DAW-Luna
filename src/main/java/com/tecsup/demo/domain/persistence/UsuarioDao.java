package com.tecsup.demo.domain.persistence;

import com.tecsup.demo.domain.entities.Usuario;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface UsuarioDao extends CrudRepository<Usuario, Integer> {
    public Optional<Usuario> findByUsername(String username);
}
