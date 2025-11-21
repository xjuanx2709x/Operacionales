package com.example.ProductosSistemasOp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ProductosSistemasOp.model.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Integer>{

}
