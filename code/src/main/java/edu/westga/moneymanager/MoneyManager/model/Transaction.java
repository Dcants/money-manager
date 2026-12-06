package edu.westga.moneymanager.MoneyManager.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Models transactions that go in and out of the money manager.
 *
 * @author Demetrius McCants
 * @version 1.0
 */
public class Transaction {
	private double amount;
	private LocalDateTime dateTime;
	private String item;
	private TypeOfTransaction type;
	private Category category;
	private Recurrence recurs;

	/**
	 * Creates transactions using an amount, date, and description of the
	 * transaction.
	 *
	 * @param amount      the amount of the transaction.
	 * @param dateTime    the date & time at which the transaction occurred.
	 * @param item        what the transaction is.
	 * @param type        the type of transaction.
	 * @param category    the category of the transaction.
	 * @param recurs      how often the transaction recurs.
	 * @precondition amount cannot be less than or equal to 0.
	 * @precondition item cannot be null or empty.
	 * @precondition type cannot be null.
	 * @precondition category cannot be null.
	 * @precondition recurs cannot be null.
	 * @postcondition a transaction with an amount, dateTime, description, type, category, and recurrence has
	 *                been made.
	 */
	public Transaction(double amount, LocalDateTime dateTime, String item, TypeOfTransaction type, Category category, Recurrence recurs) {
		if (amount <= 0) {
			throw new IllegalArgumentException("The amount cannot be less than or equal to 0.");
		}
		if (item == null) {
			throw new IllegalArgumentException("Item cannot be null.");
		}
		if (item.isEmpty()) {
			throw new IllegalArgumentException("Item cannot be empty.");
		}
		if (type == null) {
			throw new IllegalArgumentException("Type cannot be null.");
		}
		if (category == null) {
		    throw new IllegalArgumentException("Category cannot be null");
		}
		if (recurs == null) {
		    throw new IllegalArgumentException("Recurs cannot be null");
		}

		this.amount = amount;
		this.dateTime = dateTime;
		this.item = item;
		this.type = type;
		this.category = category;
		this.recurs = recurs;
	}
	
	

	/**
	 * Gets the amount of the transaction.
	 *
	 * @precondition none.
	 * @return the amount of the transaction.
	 */
	public double getAmount() {
		return this.amount;
	}

	/**
	 * Gets the dateTime of the transaction.
	 *
	 * @precondition none.
	 * @return the dateTime of the transaction.
	 */
	public LocalDateTime getDateTime() {
		return this.dateTime;
	}

	/**
	 * Gets the item of the transaction.
	 *
	 * @precondition none.
	 * @return the item of the transaction.
	 */
	public String getItem() {
		return this.item;
	}

	/**
	 * Gets the type of the transaction.
	 *
	 * @precondition none.
	 * @return the transaction's type.
	 */
	public TypeOfTransaction getType() {
		return this.type;
	}

	/**
	* Gets the category of the transaction.
	*
	* @precondition none.
	* @return the transaction's category.
    */
	public Category getCategory() {
	    return this.category;
	}

	/**
	 * Gets the recurrence of the transaction.
	 *
	 * @precondition none.
	 * @return the transaction's recurrence.
	 */
	public Recurrence getRecurrence() {
	    return this.recurs;
	}

	/**
	 * Provides a textual description of the transaction.
	 *
	 * @precondition none.
	 * @return the description of the transaction.
	 */
	public String toString() {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm a");
		String formattedDate = this.dateTime.format(formatter);
		return  "[" + this.recurs + "]" + "[" + this.category +"]" + "[" + this.type + "] " + formattedDate + " | $" + this.amount + " - " + this.item;
	}

}
