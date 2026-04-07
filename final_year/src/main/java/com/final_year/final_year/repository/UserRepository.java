package com.final_year.final_year.repository;

import com.final_year.final_year.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
