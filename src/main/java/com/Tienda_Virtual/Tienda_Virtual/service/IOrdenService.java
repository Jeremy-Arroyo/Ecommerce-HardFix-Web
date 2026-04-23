package com.Tienda_Virtual.Tienda_Virtual.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.Tienda_Virtual.Tienda_Virtual.model.Orden;
import com.Tienda_Virtual.Tienda_Virtual.model.Usuario;

@Service
public interface IOrdenService {
    List<Orden> findAll();

    Optional<Orden> findById(Integer id);

    Orden save(Orden orden);

    String generarNumeroOrden();

    List<Orden> findByUsuario(Usuario usuario);

}
