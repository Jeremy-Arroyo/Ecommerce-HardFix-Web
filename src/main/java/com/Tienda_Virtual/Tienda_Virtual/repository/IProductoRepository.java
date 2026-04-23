package com.Tienda_Virtual.Tienda_Virtual.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Tienda_Virtual.Tienda_Virtual.model.Producto;
@Repository
public interface IProductoRepository extends JpaRepository<Producto, Integer> {

}
