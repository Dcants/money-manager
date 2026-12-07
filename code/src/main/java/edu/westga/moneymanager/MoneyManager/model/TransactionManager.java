package edu.westga.moneymanager.MoneyManager.model;

import java.util.ArrayList;
import java.time.YearMonth;

/**
 * Models the transaction manager that performs actions with the transactions.
 *
 * @author Demetrius McCants
 * @version 1.0
 */
public class TransactionManager {
	private ArrayList<Transaction> transactions;

	/**
	 * Creates transaction managers to manage the transactions.
	 *
	 * @precondition none.
	 * @postcondition a transaction manager is made.
	 */
	public TransactionManager() {
		this.transactions = new ArrayList<Transaction>();
	}

	/**
	 * Adds a transaction to the list.
	 *
	 * @param transaction the transaction to be added.
	 * @precondition transaction can't be null.
	 * @postcondition the transaction was added to the list of transactions.
	 */
	public void addTransaction(Transaction transaction) {
		if (transaction == null) {
			throw new IllegalArgumentException("Transaction cannot be null.");
		}
		this.transactions.add(transaction);
	}

	/**
	 * Removes a transaction from the list.
	 *
     * @param transaction the transaction to be removed
     * @precondition transaction can't be null.
     * @postcondition the transaction was removed from the list of transactions.
     */
	public void removeTransaction(Transaction transaction) {
	    if (transaction == null) {
			throw new IllegalArgumentException("Transaction cannot be null.");
		}
		this.transactions.remove(transaction);
	}

	/**
	 * Gets the log of transactions.
	 *
	 * @precondition none.
	 * @return the list of transactions.
	 */
	public ArrayList<Transaction> getTransactions() {
		return new ArrayList<Transaction>(this.transactions);
	}

	/**
	 * Gets all income transactions in the list.
	 *
	 * @precondition none
	 * @return the amount of all incomes in the list.
	 */
	public ArrayList<Transaction> getIncome() {
	    ArrayList<Transaction> result = new ArrayList<>();
		for (Transaction transaction : this.transactions) {
		    if (transaction.getType() == TypeOfTransaction.INCOME) {
				result.add(transaction);
			}
		}
		return result;
	}

	/**
	 * Gets all expense transactions in the list.
	 *
	 * @precondition none
	 * @return the amount of all expenses in the list.
	 */
	public ArrayList<Transaction> getExpense() {
	    ArrayList<Transaction> result = new ArrayList<>();
		for (Transaction transaction : this.transactions) {
		    if (transaction.getType() == TypeOfTransaction.EXPENSE) {
				result.add(transaction);
			}
		}
		return result;
	}

	/**
	 * gets the net total of a given year.
	 *
	 *@precondition none
     * @param year the year you would like to total.
     * @return the net total of the given year.
     */
	public double getAnnualTotal(int year) {
	    double total = 0;
		for (Transaction transaction : this.transactions) {
		    if (transaction.getDateTime().getYear() == year) {
				total = this.calculateMonthlyTotal(total, transaction);
			}
		}
		return total;
	}

	/**
	 * gets the net total of a given month.
	 *
	 * @precondition none
     * @param month the month you would like to total.
     * @return the net total of the given month.
     */
	public double getMonthylTotal(YearMonth month) {
	    double total = 0;
		for (Transaction transaction : this.transactions) {
		    if (YearMonth.from(transaction.getDateTime()).equals(month)) {
				total = this.calculateMonthlyTotal(total, transaction);
			}
		}
		return total;
	}

	private double calculateMonthlyTotal(double total, Transaction transaction) {
		if (transaction.getType() == TypeOfTransaction.INCOME) {
		    total += transaction.getAmount();
		} else {
		    total -= transaction.getAmount();
		}
		return total;
	}

	/**
	 * Gets the total amount of money spent in a certain category.
	 *
	 * @precondition none
     * @param category the category you want to total up.
     * @return the total amount spent in a given category.
     */
	public ArrayList<Double> getTotalByCategory(Category category) {
	    ArrayList<Double> result = new ArrayList<>();
		for (Transaction transaction : this.transactions) {
		    if (transaction.getCategory() == category) {
				result.add(transaction.getAmount());
			}
		}
		return result;
	}
	
	/**
	 * Calculates the percentage of the given category, default is expense,
	 * to calculate percentage of income use the 2 parameter version and specify income.
	 * 
	 * @precondition none
	 * @param category the category you want to calculate
	 * @return the percentages of the given category
	 */
	public ArrayList<Double> calculatePercentageByCategory(Category category) {
		return this.calculatePercentageByCategory(category, TypeOfTransaction.EXPENSE);
	}

	/**
	 * Calculates the percentage of the given type and category.
	 *
	 * @precondition none
     * @param category the category you would like to get the percentage of.
     * @param type the type of transaction you would like to get the percentage of.
     * @return the percentages of the given Category and Type.
     */
	public ArrayList<Double> calculatePercentageByCategory(Category category, TypeOfTransaction type) {
	    ArrayList<Double> result = new ArrayList<>();

		double total = 0;
		for (Transaction transaction : this.transactions) {
		    if (transaction.getType() == type) {
		    	total += transaction.getAmount();
		    }
		}
		if (total == 0) {
		    return result;
		}

		for (Transaction transaction : this.transactions) {
		    if (transaction.getType() == type && transaction.getCategory() == category) {
				result.add(transaction.getAmount() / total * 100);
			}
		}
		return result;
	}

	/**
	 * Reorders this class's list in place so that every transaction matching both the
	 * given type and category come first.
	 *
	 * @precondition none
     * @param type the type of transaction you want to sort by.
     * @param category the category you want to sort by.
     * @postcondition the list will be reordered with matching type and category appearing first.
     */
	public void sortByTypeAndCategory(TypeOfTransaction type, Category category) {
	    this.transactions.sort((a, b) -> {
			boolean aMatches = a.getType() == type && a.getCategory() == category;
			boolean bMatches = b.getType() == type && b.getCategory() == category;
			if (aMatches == bMatches) {
			    return 0;
			}
			if (aMatches) {
			    return -1;
			}
			return 1;
		});
	}
}
