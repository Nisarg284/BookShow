package com.n23.bookshow.booking.repository;

import com.n23.bookshow.booking.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {

    Optional<User> findByIdAndActiveTrue(Long id);
}
