package com.alanacloset.Alana.closet.infrastructure.repository.Users;

import com.alanacloset.Alana.closet.infrastructure.entitys.Users.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<Users, Long> {
    Optional<Users> findByEmail(String email);
}
