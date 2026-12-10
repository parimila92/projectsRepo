package com.vcube.expensetracker1.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.expensetracker1.model.ExpenseTracker;
import com.vcube.expensetracker1.repo.ExpensetrackerRepo;

// implementing the business logic
@Service
public class ExpenseTrackerImpl implements ExpenseTrackerService {

	@Autowired
	ExpensetrackerRepo expenseTrackerRepo;

	@Override
	public ExpenseTracker createExpense(ExpenseTracker expensetracker) {
		return expenseTrackerRepo.save(expensetracker); // creating
	}

	@Override
	public List<ExpenseTracker> getAllExpenses() {
		return expenseTrackerRepo.findAll(); // reading all the rows
	}

	@Override
	public ExpenseTracker getExpenseById(Long expenseId) {
		return expenseTrackerRepo.findById(expenseId).get();
	} // optional dhantlo manam id tho get cheyalante get(); use cheyali

	@Override
	public List<ExpenseTracker> getExpense(String category) {
		return expenseTrackerRepo.findByCategory(category); // user defined method
	}

	@Override
	public List<ExpenseTracker> deleteExpense(ExpenseTracker expensetracker, Long expenseId) {
		return null;
	}

	@Override
	public ExpenseTracker updateExpense(ExpenseTracker expenseTracker, Long expenseId) {

		ExpenseTracker dbExpenseTracker = expenseTrackerRepo.findById(expenseId).orElseThrow();

		dbExpenseTracker.setAmount(expenseTracker.getAmount());
		dbExpenseTracker.setCategory(expenseTracker.getCategory());
		dbExpenseTracker.setDiscription(expenseTracker.getDiscription());
		dbExpenseTracker.setExpenseDate(expenseTracker.getExpenseDate());
		dbExpenseTracker.setLocation(expenseTracker.getLocation());
		dbExpenseTracker.setMerchantName(expenseTracker.getMerchantName());
		dbExpenseTracker.setPaymentMode(expenseTracker.getPaymentMode());
		dbExpenseTracker.setTitle(expenseTracker.getTitle());

		return expenseTrackerRepo.save(dbExpenseTracker);
	}

	@Override
	public void deleteExpense(Long expenseId) {
		expenseTrackerRepo.deleteById(expenseId);
	}

}
