package com.example.expensetracker.Repository;
import com.example.expensetracker.Model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense ,Long> {
	// creation of this Repository is to interact with database
	

}
