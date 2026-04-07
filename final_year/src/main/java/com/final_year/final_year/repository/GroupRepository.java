package com.final_year.final_year.repository;

import com.final_year.final_year.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GroupRepository extends JpaRepository<Room, Long> {
}
