package edu.westga.moneymanager.MoneyManager.viewmodel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;

import edu.westga.moneymanager.MoneyManager.model.Category;
import edu.westga.moneymanager.MoneyManager.model.Recurrence;
import edu.westga.moneymanager.MoneyManager.model.Transaction;
import edu.westga.moneymanager.MoneyManager.model.TransactionManager;
import edu.westga.moneymanager.MoneyManager.model.TypeOfTransaction;

/**
 * Test class for the LogWindow of the viewmodel package.
 * 
 * @author Demetrius McCants
 * @version 1.1
 */
public class LogWindowViewModelTest {

	@Test
	public void testConstructorWithEmptyManagerStartsEmpty() {
		LogWindowViewModel viewModel = new LogWindowViewModel(new TransactionManager());

		assertEquals(0, viewModel.getObservableLog().size(), "Checking that the observable list starts empty.");
	}

	@Test
	public void testConstructorShowsTransactionsAlreadyInManager() {
		TransactionManager manager = new TransactionManager();
		Transaction groceries = new Transaction(50.00, LocalDateTime.now(), "Groceries", TypeOfTransaction.EXPENSE,
				Category.GROCERIES, Recurrence.ONE_TIME);
		Transaction paycheck = new Transaction(900.00, LocalDateTime.now(), "Paycheck", TypeOfTransaction.INCOME,
				Category.PAYCHECK, Recurrence.WEEKLY);
		manager.addTransaction(groceries);
		manager.addTransaction(paycheck);

		LogWindowViewModel viewModel = new LogWindowViewModel(manager);

		assertEquals(2, viewModel.getObservableLog().size(), "Checking that both transactions are in the log.");
		assertEquals(groceries, viewModel.getObservableLog().get(0), "Checking the first transaction.");
		assertEquals(paycheck, viewModel.getObservableLog().get(1), "Checking the second transaction.");
	}

	@Test
	public void testConstructorWithNullManager() {
		assertThrows(IllegalArgumentException.class, () -> {
			new LogWindowViewModel(null);
		});
	}
}