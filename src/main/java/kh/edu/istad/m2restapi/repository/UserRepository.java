package kh.edu.istad.m2restapi.repository;

import kh.edu.istad.m2restapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {

    @Query(
            value = """
            SELECT EXISTS(
                SELECT u.id, u.username
                FROM User AS u
                WHERE u.username = ?1
            )
            """,
            nativeQuery = false
    )
    boolean checkUsername(String username);


    boolean existsByUsername(String username);

    Optional<User> findByUsername(String name);

    Optional<User> findByUsernameAndIsActive(String username, Boolean isActive);

    List<User> findByIsActive(Boolean isActive);

}
