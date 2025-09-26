package com.logi.crudApiExpose.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.logi.crudApiExpose.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

}
