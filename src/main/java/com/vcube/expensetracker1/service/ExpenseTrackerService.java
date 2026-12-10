package com.vcube.expensetracker1.service;

import java.util.List;


import com.vcube.expensetracker1.model.ExpenseTracker;

// interface tells us what to do ,not how to do -->declaration
public interface ExpenseTrackerService {

	// create a expense
  public abstract ExpenseTracker createExpense(ExpenseTracker expensetracker);
  
	// read all the expenses
  public abstract List<ExpenseTracker> getAllExpenses();	
  
   // read expenses by Id
  public abstract ExpenseTracker getExpenseById(Long expenseId);
  
	// read expense by category
  public abstract List<ExpenseTracker> getExpense(String category);
  
    // delete expense
  public abstract List<ExpenseTracker> deleteExpense(ExpenseTracker expensetracker,Long expenseId);	
    
	// deleteExpense by Id
  public abstract void deleteExpense(Long expenseId);
  
  
  // update expense
  public ExpenseTracker updateExpense(ExpenseTracker expenseTracker, Long expenseId);

	
	
	
	
}
