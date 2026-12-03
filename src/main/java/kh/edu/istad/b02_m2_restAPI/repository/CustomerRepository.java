package kh.edu.istad.b02_m2_restAPI.repository;

import kh.edu.istad.b02_m2_restAPI.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CustomerRepository extends JpaRepository<Customer, UUID> {
}