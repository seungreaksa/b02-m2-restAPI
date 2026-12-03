package kh.edu.istad.b02_m2_restAPI.repository;

import kh.edu.istad.b02_m2_restAPI.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
}