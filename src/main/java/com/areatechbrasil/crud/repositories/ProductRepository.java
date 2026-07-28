package com.areatechbrasil.crud.repositories;

import com.areatechbrasil.crud.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {


}
