package com.SafeRoute.safepath.user;

import com.SafeRoute.safepath.incident.SafeModal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface UserRepo  extends JpaRepository<User,Long> {
  Optional<User> findByEmail(String email);
}
