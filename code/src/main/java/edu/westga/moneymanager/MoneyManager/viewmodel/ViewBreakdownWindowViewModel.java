package edu.westga.moneymanager.MoneyManager.viewmodel;

import java.time.Month;
import java.util.List;
import edu.westga.moneymanager.MoneyManager.model.Category;
import edu.westga.moneymanager.MoneyManager.model.Transaction;
import edu.westga.moneymanager.MoneyManager.model.TransactionManager;
import edu.westga.moneymanager.MoneyManager.model.TypeOfTransaction;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.chart.PieChart;

/**
 * Manages the view mode for the ViewBreakdownWindow
 *
 * @author Andrew Sgubin
 * @version 1.0
 */
public class ViewBreakdownWindowViewModel {
	private TransactionManager manager;
	private ObservableList<Transaction> observableLog;
	private Integer year;
	private Month month;
	private TypeOfTransaction type;

	/**
	 * Creates the view model using the transaction manager that is shared between
	 * all of the windows, so the log shows every transaction added so far.
	 *
	 * @param manager the shared transaction manager.
	 * @precondition manager cannot be null.
	 * @postcondition the ViewBreakdownWindow is made and the breakdown holds the
	 *                manager's transactions.
	 */
	public ViewBreakdownWindowViewModel(TransactionManager manager) {
		if (manager == null) {
			throw new IllegalArgumentException("Manager cannot be null.");
		}
		this.manager = manager;
		this.observableLog = FXCollections.observableArrayList(this.manager.getTransactions());
	}

	/**
	 * Sets the year
	 * 
	 * @param year the year
	 * @precondition none
	 * @postcondition year is changed.
	 */
	public void setYear(Integer year) {
		this.year = year;
	}

	/**
	 * Sets the year
	 * 
	 * @param month the month
	 * @precondition none
	 * @postcondition month is changed.
	 */
	public void setMonth(Month month) {
		this.month = month;
	}

	/**
	 * Sets the year
	 * 
	 * @param type the type of transaction
	 * @precondition none
	 * @postcondition type is changed.
	 */
	public void setTypeOfTransaction(TypeOfTransaction type) {
		this.type = type;
	}

	/**
	 * Gets the data for the piechart broken down by the specifications stated by
	 * the user.
	 * 
	 * @return the data for the pie chart.
	 */
	public ObservableList<PieChart.Data> getCategoryBreakdownData() {
		List<Transaction> sourceList;
		if (this.type == TypeOfTransaction.EXPENSE) {
			sourceList = this.manager.getExpense();
		} else if (this.type == TypeOfTransaction.INCOME) {
			sourceList = this.manager.getIncome();
		} else {
			sourceList = this.manager.getTransactions();
		}
		ObservableList<PieChart.Data> pieData = FXCollections.observableArrayList();
		for (Category category : Category.values()) {
			double categoryTotal = 0.0;
			for (Transaction tx : sourceList) {
				if (tx.getCategory() != category) {
					continue;
				}
				if (this.year != null && tx.getDateTime().getYear() != this.year) {
					continue;
				}
				if (this.month != null && tx.getDateTime().getMonth() != this.month) {
					continue;
				}
				categoryTotal += tx.getAmount();
			}
			if (categoryTotal > 0) {
				pieData.add(new PieChart.Data(category.toString(), categoryTotal));
			}
		}
		return pieData;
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