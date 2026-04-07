package com.final_year.final_year.repository;

import com.final_year.final_year.entity.ExpenseSplit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExpensesplitRepository extends JpaRepository<ExpenseSplit, Long> {
}
