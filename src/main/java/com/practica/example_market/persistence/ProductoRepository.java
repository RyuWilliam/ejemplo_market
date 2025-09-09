package com.practica.example_market.persistence;

import com.practica.example_market.persistence.CRUD.ProductoCRUDRepository;
import com.practica.example_market.persistence.entity.Producto;

import java.util.List;
import java.util.Optional;

public class ProductoRepository {

    private final ProductoCRUDRepository productoCRUDRepository;

    public ProductoRepository(ProductoCRUDRepository productoCRUDRepository) {
        this.productoCRUDRepository = productoCRUDRepository;
    }

    public List<Producto> getAll(){
        return (List<Producto>) productoCRUDRepository.findAll();
    }

    public List<Producto> findByIdCategoria(int idCategoria){
        return productoCRUDRepository.findByIdCategoriaOrderByNombreAsc(idCategoria);
    }
    public Optional<List<Producto>> findByStock(int cantidadStock){
        return productoCRUDRepository.findByCantidadStockLessThanAndEstado(cantidadStock,true);
    }


}
