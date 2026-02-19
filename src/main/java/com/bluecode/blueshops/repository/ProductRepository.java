package com.bluecode.blueshops.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bluecode.blueshops.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

}
