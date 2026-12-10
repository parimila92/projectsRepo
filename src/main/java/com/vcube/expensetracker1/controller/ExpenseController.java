package com.vcube.expensetracker1.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.expensetracker1.model.ExpenseTracker;
import com.vcube.expensetracker1.service.ExpenseTrackerService;

//creating mapping 
//http://localhost:9999/expense/ -->common end point URL
@RestController
@RequestMapping("/expense") // --->common generic end point create cheskunam
public class ExpenseController {

	@Autowired
	ExpenseTrackerService expensetrackers;

	@PostMapping("/create")
	ExpenseTracker createExpense(@RequestBody ExpenseTracker expensetracker) {
		return expensetrackers.createExpense(expensetracker);
	}

	@PutMapping("/update/{expenseId}")
	ExpenseTracker updateExpense(@PathVariable Long expenseId, @RequestBody ExpenseTracker expensetracker) {
		return expensetrackers.updateExpense(expensetracker, expenseId);
	}

	@GetMapping("/getExpenses")
	List<ExpenseTracker> getAllExpenses() {
		return expensetrackers.getAllExpenses();
	}

	@GetMapping("/getExpense/{expenseId}")
	ExpenseTracker getExpense(@PathVariable Long expenseId) {
		return expensetrackers.getExpenseById(expenseId);
	}

	@GetMapping("/getExpense/cat/{category}")
	List<ExpenseTracker> getExpense(@PathVariable String category) {
		return expensetrackers.getExpense(category);
	}

	@DeleteMapping("/del/{expenseId}")
	String deleteExpense(@PathVariable Long expenseId) {
		expensetrackers.deleteExpense(expenseId);
		return "Expense with ID " + expenseId + "Deleted Successfully ";
	}

}
