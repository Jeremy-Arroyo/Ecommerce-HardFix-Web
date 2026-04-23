package com.Tienda_Virtual.Tienda_Virtual.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Tienda_Virtual.Tienda_Virtual.model.Orden;
import com.Tienda_Virtual.Tienda_Virtual.model.Usuario;

@Repository
public interface IOrdenRepository extends JpaRepository<Orden, Integer> {
    List<Orden> findByUsuario(Usuario usuario);
}
