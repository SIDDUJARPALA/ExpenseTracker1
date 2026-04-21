package com.example.expensetracker.Service;

import java.util.*;
import com.example.expensetracker.Repository.*;
import com.example.expensetracker.Model.Expense;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class ExpenseService {
	
	@Autowired
	private ExpenseRepository expenseRepository;
	
	public List<Expense>getAllExpenses(){
		return expenseRepository.findAll(); // get the all details of expenses
	}
	
	public void saveExpenses( Expense expense) {
		expenseRepository.save(expense);     // save the expense details
	}
	
	public Expense getExpenseById(long id) {
		return expenseRepository.findById(id).orElse(null);
	}
	
	public void deleteExpenseById(long id) {
		expenseRepository.deleteById(id);
	}

}
