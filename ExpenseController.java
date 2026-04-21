package com.example.expensetracker.Controller;

import java.math.BigDecimal;
import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import com.example.expensetracker.Service.ExpenseService;
import com.example.expensetracker.Model.Expense;


@Controller
@RequestMapping({"/", "/Expenses"})
public class ExpenseController {

	
	@Autowired
	private ExpenseService expenseService;
	
	@GetMapping
	public String viewHomePage(Model model) {
		List<Expense> expenses = expenseService.getAllExpenses();
		BigDecimal totalAmount = expenses.stream().map(Expense :: getAmount).reduce(BigDecimal.ZERO,BigDecimal::add);
		model.addAttribute("expenses",expenses);
		model.addAttribute("totalAmount", totalAmount);
		return "index";
	}
	
	@GetMapping("/addExpense")
	public String showAddExpensePage(Model model) {
		Expense expense = new Expense();
		model.addAttribute("expense", expense);
		return "add-expense";
	}
	@PostMapping("/saveExpense")
	public String saveExpense(@ModelAttribute("expense") Expense expense ,Model model) {
		expenseService.saveExpenses(expense);
		return "redirect:/";
	}
	
	@GetMapping("editExpense/{id}")
	public String showUpdateExpensePage(@PathVariable("id") long id ,Model model ) {
		Expense expense = expenseService.getExpenseById(id);
		model.addAttribute("expense", expense);
		return "update-expense";
	}
	
	@PostMapping("/updateExpense/{id}")
	public String updateExpense(@PathVariable("id") long id ,@ModelAttribute("expense") Expense expense) {
		Expense exstingExpense = expenseService.getExpenseById(id);
		exstingExpense.setDescription(expense.getDescription());
		exstingExpense.setAmount(expense.getAmount());
		expenseService.saveExpenses(exstingExpense);
		return "redirect:/";
	}
	
	@GetMapping("deleteMapping/{id}")
	public String deleteExpense(@PathVariable("id")long id) {
		expenseService.deleteExpenseById(id);
		return "redirect:/";
	}

}
