package kh.edu.istad.b02_m2_restAPI.repository;

import kh.edu.istad.b02_m2_restAPI.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {
}