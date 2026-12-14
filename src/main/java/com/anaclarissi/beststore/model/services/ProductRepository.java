package com.anaclarissi.beststore.model.services;

import com.anaclarissi.beststore.model.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {
}
