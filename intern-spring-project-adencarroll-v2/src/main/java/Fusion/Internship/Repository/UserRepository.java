package Fusion.Internship.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Fusion.Internship.Entities.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
   // Optional<User> findByUserInfoEmailAndUserInfoPassword(String email, String password);
    Optional<User> findByUserInfoEmail(String email);
}
 