package com.Tienda_Virtual.Tienda_Virtual.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Tienda_Virtual.Tienda_Virtual.model.Orden;
import com.Tienda_Virtual.Tienda_Virtual.model.Usuario;
import com.Tienda_Virtual.Tienda_Virtual.repository.IOrdenRepository;

@Service
public class OrdenServiceImpl implements IOrdenService {
    @Autowired
    private IOrdenRepository ordenRepository;

    @Override
    public Orden save(Orden orden) {
        return ordenRepository.save(orden);
    }

    @Override
    public List<Orden> findAll() {
        return ordenRepository.findAll();
    }

    public String generarNumeroOrden() {
        int numero = 0;
        String numeroConcatendado = "";
        List<Orden> Ordenes = findAll();
        List<Integer> numeros = new ArrayList<Integer>();
        Ordenes.stream().forEach(o -> numeros.add(Integer.parseInt(o.getNumero())));
        if (Ordenes.isEmpty()) {
            numero = 1;
        } else {
            numero = numeros.stream().max(Integer::compare).get();
            numero++;
        }
        if (numero < 10) {
            numeroConcatendado = "000000000" + String.valueOf(numero);
        } else if (numero < 100) {
            numeroConcatendado = "00000000" + String.valueOf(numero);
        } else if (numero < 1000) {
            numeroConcatendado = "0000000" + String.valueOf(numero);
        } else if (numero < 10000) {
            numeroConcatendado = "000000" + String.valueOf(numero);
        }

        return numeroConcatendado;
    }

    @Override
    public List<Orden> findByUsuario(Usuario usuario) {
        return ordenRepository.findByUsuario(usuario);
    }

    @Override
    public Optional<Orden> findById(Integer id) {
        return ordenRepository.findById(id);
    }

}
