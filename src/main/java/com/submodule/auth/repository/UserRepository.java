package com.submodule.auth.repository;

import com.submodule.auth.dto.UserDto;
import com.submodule.auth.dto.response.UserResponse;
import com.submodule.auth.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {

   Optional<User> findByEmail(String email);
   boolean existsByEmail(String email);
}
