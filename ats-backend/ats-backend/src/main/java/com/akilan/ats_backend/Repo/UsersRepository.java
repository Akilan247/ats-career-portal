package com.akilan.ats_backend.Repo;

import com.akilan.ats_backend.Entity.Users;
import org.apache.catalina.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsersRepository extends JpaRepository<Users, Long> {
    boolean existsByUsername(String userName);

    boolean existsByEmail(String email);

    Optional<Users> findByUsername(String username);

//    Users findByUserName(String akilan);
//    Optional<Users> findByUserName(String username);
//    Optional<Users> findByEmail(String email);
}
