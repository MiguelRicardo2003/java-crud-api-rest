package com.dev.apirest.Controllers;

import com.dev.apirest.Repositories.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.dev.apirest.Entities.Producto;
import java.util.List;


@RestController
@RequestMapping("/productos")
public class ProductoController {

    //Instancia de repository
    @Autowired
    private ProductoRepository productoRepository;

    //Obtener todos los productos
    @GetMapping("")
    public List<Producto> getAllProductos() {
        return productoRepository.findAll();

    }

    //Obtener productos por id
    @GetMapping("/{id}")
    public Producto getAllIdProducto(@PathVariable Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No existe el producto con el id: " + id) );

    }

    //Guardar productos
    @PostMapping("")
    public Producto createProducto (@RequestBody Producto producto) {
        return productoRepository.save(producto);
    }

    //Actualizar productos
    @PutMapping("/{id}")
    public Producto updateProducto(@PathVariable Long id, @RequestBody Producto productoDetails) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No existe el producto con el id: " + id) );

        producto.setNombre(productoDetails.getNombre());
        producto.setPrecio(productoDetails.getPrecio());

        //Devolver producto actualizado
        return productoRepository.save(producto);
    }

    //Borrar productos
    @DeleteMapping("/{id}")
    public String deleteProducto(@PathVariable Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No se encontro el producto con el id: " + id) );

        productoRepository.delete(producto);
        return "El Producto con "+id+ " fue eliminado correctamente";
    }
}
