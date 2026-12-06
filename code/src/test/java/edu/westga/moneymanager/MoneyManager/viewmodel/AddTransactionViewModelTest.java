package edu.westga.moneymanager.MoneyManager.viewmodel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import edu.westga.moneymanager.MoneyManager.model.Category;
import edu.westga.moneymanager.MoneyManager.model.Recurrence;
import edu.westga.moneymanager.MoneyManager.model.Transaction;
import edu.westga.moneymanager.MoneyManager.model.TransactionManager;
import edu.westga.moneymanager.MoneyManager.model.TypeOfTransaction;

/**
 * Test class for the AddTransactionWindow of the viewmodel package.
 * 
 * @author Demetrius McCants
 * @version 1.0
 */
public class AddTransactionViewModelTest {
	private TransactionManager manager;
	private AddTransactionViewModel viewModel;

	@BeforeEach
	public void setUp() {
		this.manager = new TransactionManager();
		this.viewModel = new AddTransactionViewModel(this.manager);
	}

	@Test
	public void testConstructorWithNullManager() {
		assertThrows(IllegalArgumentException.class, () -> {
			new AddTransactionViewModel(null);
		});
	}

	@Test
	public void testAddValidExpense() {
		Transaction added = this.viewModel.addTransaction("50.25", "Groceries", TypeOfTransaction.EXPENSE,
				Category.GROCERIES, Recurrence.ONE_TIME);

		assertEquals(50.25, added.getAmount(), 0.001);
		assertEquals("Groceries", added.getItem());
		assertEquals(TypeOfTransaction.EXPENSE, added.getType());
		assertEquals(Category.GROCERIES, added.getCategory());
		assertEquals(Recurrence.ONE_TIME, added.getRecurrence());
		assertEquals(1, this.manager.getTransactions().size());
		assertEquals(added, this.manager.getTransactions().get(0));
	}

	@Test
	public void testAddValidIncome() {
		Transaction added = this.viewModel.addTransaction("1200", "Paycheck", TypeOfTransaction.INCOME,
				Category.PAYCHECK, Recurrence.MONTHLY);

		assertEquals(TypeOfTransaction.INCOME, added.getType());
		assertEquals(1, this.manager.getIncome().size());
	}

	@Test
	public void testAddSeveralTransactionsInARow() {
		this.viewModel.addTransaction("10", "Coffee", TypeOfTransaction.EXPENSE, Category.SHOPPING,
				Recurrence.ONE_TIME);
		this.viewModel.addTransaction("15.99", "Streaming", TypeOfTransaction.EXPENSE, Category.SUBSCRIPTIONS,
				Recurrence.MONTHLY);
		this.viewModel.addTransaction("300", "Freelance", TypeOfTransaction.INCOME, Category.SIDE_HUSTLE,
				Recurrence.ONE_TIME);

		assertEquals(3, this.manager.getTransactions().size());
	}

	@Test
	public void testAddTrimsAmountAndItem() {
		Transaction added = this.viewModel.addTransaction("  42.50  ", "  Gas  ", TypeOfTransaction.EXPENSE,
				Category.TRANSPORTATION, Recurrence.WEEKLY);

		assertEquals(42.50, added.getAmount(), 0.001);
		assertEquals("Gas", added.getItem());
	}

	@Test
	public void testAddWithEmptyAmount() {
		this.assertNotAdded("Please enter an amount.", "", "Gas", TypeOfTransaction.EXPENSE, Category.TRANSPORTATION,
				Recurrence.ONE_TIME);
	}

	@Test
	public void testAddWithNullAmount() {
		this.assertNotAdded("Please enter an amount.", null, "Gas", TypeOfTransaction.EXPENSE, Category.TRANSPORTATION,
				Recurrence.ONE_TIME);
	}

	@Test
	public void testAddWithNonNumericAmount() {
		this.assertNotAdded("Amount must be a valid number.", "twelve", "Gas", TypeOfTransaction.EXPENSE,
				Category.TRANSPORTATION, Recurrence.ONE_TIME);
	}

	@Test
	public void testAddWithNotANumberAmount() {
		this.assertNotAdded("Amount must be a valid number.", "NaN", "Gas", TypeOfTransaction.EXPENSE,
				Category.TRANSPORTATION, Recurrence.ONE_TIME);
	}

	@Test
	public void testAddWithInfiniteAmount() {
		this.assertNotAdded("Amount must be a valid number.", "Infinity", "Gas", TypeOfTransaction.EXPENSE,
				Category.TRANSPORTATION, Recurrence.ONE_TIME);
	}

	@Test
	public void testAddWithNegativeAmount() {
		this.assertNotAdded("Amount must be a positive number.", "-5", "Gas", TypeOfTransaction.EXPENSE,
				Category.TRANSPORTATION, Recurrence.ONE_TIME);
	}

	@Test
	public void testAddWithZeroAmount() {
		this.assertNotAdded("Amount must be a positive number.", "0", "Gas", TypeOfTransaction.EXPENSE,
				Category.TRANSPORTATION, Recurrence.ONE_TIME);
	}

	@Test
	public void testAddWithEmptyItem() {
		this.assertNotAdded("Please enter an item.", "5", "", TypeOfTransaction.EXPENSE, Category.TRANSPORTATION,
				Recurrence.ONE_TIME);
	}

	@Test
	public void testAddWithBlankItem() {
		this.assertNotAdded("Please enter an item.", "5", "   ", TypeOfTransaction.EXPENSE, Category.TRANSPORTATION,
				Recurrence.ONE_TIME);
	}

	@Test
	public void testAddWithNullItem() {
		this.assertNotAdded("Please enter an item.", "5", null, TypeOfTransaction.EXPENSE, Category.TRANSPORTATION,
				Recurrence.ONE_TIME);
	}

	@Test
	public void testAddWithNoType() {
		this.assertNotAdded("Please choose a type.", "5", "Gas", null, Category.TRANSPORTATION, Recurrence.ONE_TIME);
	}

	@Test
	public void testAddWithNoCategory() {
		this.assertNotAdded("Please choose a category.", "5", "Gas", TypeOfTransaction.EXPENSE, null,
				Recurrence.ONE_TIME);
	}

	@Test
	public void testAddWithNoRecurrence() {
		this.assertNotAdded("Please choose how often it recurs.", "5", "Gas", TypeOfTransaction.EXPENSE,
				Category.TRANSPORTATION, null);
	}

	private void assertNotAdded(String expectedMessage, String amountText, String item, TypeOfTransaction type,
			Category category, Recurrence recurrence) {
		IllegalArgumentException error = assertThrows(IllegalArgumentException.class, () -> {
			this.viewModel.addTransaction(amountText, item, type, category, recurrence);
		});
		assertEquals(expectedMessage, error.getMessage());
		assertEquals(0, this.manager.getTransactions().size(), "Checking that nothing was added.");
	}
}