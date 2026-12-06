package edu.westga.moneymanager.MoneyManager.viewmodel;

import edu.westga.moneymanager.MoneyManager.model.Transaction;
import edu.westga.moneymanager.MoneyManager.model.TransactionManager;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 * Manages the model of the view for the LogWindow.
 *
 * @author Demetrius McCants
 * @version 1.1
 */
public class LogWindowViewModel {
	private TransactionManager manager;
	private ObservableList<Transaction> observableLog;

	/**
	 * Creates the view model using the transaction manager that is shared between
	 * all of the windows, so the log shows every transaction added so far.
	 *
	 * @param manager the shared transaction manager.
	 * @precondition manager cannot be null.
	 * @postcondition the LogWindowViewModel is made and the log holds the manager's
	 *                transactions.
	 */
	public LogWindowViewModel(TransactionManager manager) {
		if (manager == null) {
			throw new IllegalArgumentException("Manager cannot be null.");
		}
		this.manager = manager;
		this.observableLog = FXCollections.observableArrayList(this.manager.getTransactions());
	}

	/**
	 * Gets the observable log.
	 *
	 * @precondition none.
	 * @return the observable log.
	 */
	public ObservableList<Transaction> getObservableLog() {
		return this.observableLog;
	}

}