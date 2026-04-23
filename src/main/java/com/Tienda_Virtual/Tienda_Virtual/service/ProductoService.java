package com.Tienda_Virtual.Tienda_Virtual.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.Tienda_Virtual.Tienda_Virtual.model.Producto;
@Service
public interface ProductoService {
    public Producto Save(Producto producto);

    public Optional<Producto> get(Integer id);

    public void update(Producto producto);

    public void delete(Integer id);

    public List<Producto> findAll();
}
