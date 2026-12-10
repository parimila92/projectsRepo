package com.vcube.expensetracker1.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vcube.expensetracker1.model.ExpenseTracker;

@Repository
public interface ExpensetrackerRepo extends JpaRepository<ExpenseTracker,Long> {


	List<ExpenseTracker> findByCategory(String category);





	
}
