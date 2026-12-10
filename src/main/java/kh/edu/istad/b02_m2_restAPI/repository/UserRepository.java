package kh.edu.istad.b02_m2_restAPI.repository;

import kh.edu.istad.b02_m2_restAPI.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

    // JPQL Query (uses the entity name, not the table name)
    @Query("SELECT COUNT(u) > 0 FROM User u WHERE u.username = ?1")
    boolean checkUsername(String username);

    boolean existsByUsername(String username);

    Optional<User> findByUsername(String username);

    Optional<User> findByUsernameAndIsActive(String username, Boolean isActive);

    List<User> findAllByIsActive(Boolean isActive);
}