package edu.westga.moneymanager.MoneyManager.viewmodel;

import java.time.LocalDateTime;

import edu.westga.moneymanager.MoneyManager.model.Category;
import edu.westga.moneymanager.MoneyManager.model.Recurrence;
import edu.westga.moneymanager.MoneyManager.model.Transaction;
import edu.westga.moneymanager.MoneyManager.model.TransactionManager;
import edu.westga.moneymanager.MoneyManager.model.TypeOfTransaction;

/**
 * Manages the model of the view for the AddTransactionWindow.
 * 
 * @author Demetrius McCants
 * @version 1.0
 */
public class AddTransactionViewModel {
	private TransactionManager manager;

	/**
	 * Creates the view model using the transaction manager that is shared between
	 * all of the windows.
	 * 
	 * @param manager the shared transaction manager.
	 * @precondition manager cannot be null.
	 * @postcondition the AddTransactionViewModel is made.
	 */
	public AddTransactionViewModel(TransactionManager manager) {
		if (manager == null) {
			throw new IllegalArgumentException("Manager cannot be null.");
		}
		this.manager = manager;
	}

	/**
	 * Builds a transaction from the user's input and adds it to the manager. This
	 * one method handles both incomes and expenses; the type decides which one it
	 * is. The transaction is stamped with the current date and time.
	 * 
	 * @param amountText the amount the user typed in.
	 * @param item       what the transaction is.
	 * @param type       whether the transaction is an income or an expense.
	 * @param category   the category of the transaction.
	 * @param recurrence how often the transaction recurs.
	 * @precondition amountText must be a positive number.
	 * @precondition item cannot be null or blank.
	 * @precondition type, category, and recurrence cannot be null.
	 * @postcondition the transaction is added to the manager.
	 * @return the transaction that was added.
	 * @throws IllegalArgumentException with a message to show the user when any
	 *                                  input is invalid; nothing is added.
	 */
	public Transaction addTransaction(String amountText, String item, TypeOfTransaction type, Category category,
			Recurrence recurrence) {
		double amount = this.parseAmount(amountText);

		if (item == null || item.isBlank()) {
			throw new IllegalArgumentException("Please enter an item.");
		}
		if (type == null) {
			throw new IllegalArgumentException("Please choose a type.");
		}
		if (category == null) {
			throw new IllegalArgumentException("Please choose a category.");
		}
		if (recurrence == null) {
			throw new IllegalArgumentException("Please choose how often it recurs.");
		}

		Transaction transaction = new Transaction(amount, LocalDateTime.now(), item.trim(), type, category, recurrence);
		this.manager.addTransaction(transaction);
		return transaction;
	}

	private double parseAmount(String amountText) {
		if (amountText == null || amountText.isBlank()) {
			throw new IllegalArgumentException("Please enter an amount.");
		}

		double amount;
		try {
			amount = Double.parseDouble(amountText.trim());
		} catch (NumberFormatException error) {
			throw new IllegalArgumentException("Amount must be a valid number.");
		}

		if (!Double.isFinite(amount)) {
			throw new IllegalArgumentException("Amount must be a valid number.");
		}
		if (amount <= 0) {
			throw new IllegalArgumentException("Amount must be a positive number.");
		}
		return amount;
	}

}