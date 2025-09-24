package com.apirest.productos.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.apirest.productos.Model.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long>{
    
}
