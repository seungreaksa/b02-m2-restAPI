package kh.edu.istad.b02_m2_restAPI.repository;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository<Product> extends JpaRepository<Product, Integer> {
}