package kh.edu.istad.b02_m2_restAPI.repository;

import kh.edu.istad.b02_m2_restAPI.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {
}