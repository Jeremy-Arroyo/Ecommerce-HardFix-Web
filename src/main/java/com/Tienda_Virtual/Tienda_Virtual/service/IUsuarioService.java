    package com.Tienda_Virtual.Tienda_Virtual.service;

import java.util.List;
import java.util.Optional;

import com.Tienda_Virtual.Tienda_Virtual.model.Usuario;

public interface IUsuarioService {
    List<Usuario> findAll();

    Optional<Usuario> finById(Integer id);

    Usuario save(Usuario usuario);

    Optional<Usuario> findByEmail(String email);
}
