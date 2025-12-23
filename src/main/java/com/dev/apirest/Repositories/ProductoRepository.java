package com.dev.apirest.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.dev.apirest.Entities.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

}
