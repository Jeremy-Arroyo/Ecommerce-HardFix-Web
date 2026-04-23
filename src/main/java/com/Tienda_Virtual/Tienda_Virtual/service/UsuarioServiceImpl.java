package com.Tienda_Virtual.Tienda_Virtual.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Tienda_Virtual.Tienda_Virtual.model.Usuario;
import com.Tienda_Virtual.Tienda_Virtual.repository.IUsuarioRepository;

@Service
public class UsuarioServiceImpl implements IUsuarioService {
    @Autowired
    private IUsuarioRepository UsuarioRepository;

    @Override
    public Optional<Usuario> finById(Integer id) {
        return UsuarioRepository.findById(id);
    }

    @Override
    public Usuario save(Usuario usuario) {
        return UsuarioRepository.save(usuario);
    }

    @Override
    public Optional<Usuario> findByEmail(String email) {
        return UsuarioRepository.findByEmail(email);
    }

    @Override
    public List<Usuario> findAll() {
        return UsuarioRepository.findAll();
    }

}
