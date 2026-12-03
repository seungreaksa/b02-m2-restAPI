package kh.edu.istad.b02_m2_restAPI.repository;

import kh.edu.istad.b02_m2_restAPI.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

    Optional<User> findByUsername(String username);
}