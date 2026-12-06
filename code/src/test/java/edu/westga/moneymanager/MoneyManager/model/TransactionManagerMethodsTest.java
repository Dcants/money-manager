package edu.westga.moneymanager.MoneyManager.model;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;
import java.time.YearMonth;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;

/**
 * This class tests the various methods that were added to the
 * TransactionManager class.
 *
 * @author Riley Staton
 * @version 1.0
 */
public class TransactionManagerMethodsTest {
    private TransactionManager manager;
    private Transaction salary;
    private Transaction groceries;
    private Transaction rent;
    private Transaction bonus;
    private Transaction insurance;
    private Transaction fuel;

    @BeforeEach
    public void setUp() {
    	manager = new TransactionManager();
    	
        salary = new Transaction(10000.00, LocalDateTime.of(2026, 3, 1, 9, 0), "Salary",
            TypeOfTransaction.INCOME, Category.PAYCHECK, Recurrence.MONTHLY);
        bonus = new Transaction(1500.00, LocalDateTime.of(2025, 12, 25, 11, 0), "Christmas Bonus",
            TypeOfTransaction.INCOME, Category.PAYCHECK, Recurrence.ONE_TIME);
        groceries = new Transaction(300.00, LocalDateTime.of(2026, 8, 5, 14, 30), "Groceries",
            TypeOfTransaction.EXPENSE, Category.GROCERIES, Recurrence.WEEKLY);
        rent = new Transaction(1000.00, LocalDateTime.of(2026, 10, 1, 15, 15), "Rent",
            TypeOfTransaction.EXPENSE, Category.HOUSING, Recurrence.MONTHLY);
        insurance = new Transaction(150.00, LocalDateTime.of(2026, 4, 1, 9, 0), "Insurance",
            TypeOfTransaction.EXPENSE, Category.HEALTHCARE, Recurrence.MONTHLY);
        fuel = new Transaction(50.00, LocalDateTime.of(2024, 5, 17, 17, 50), "Fuel",
            TypeOfTransaction.EXPENSE, Category.TRANSPORTATION, Recurrence.ONE_TIME);
        manager.addTransaction(salary);
        manager.addTransaction(bonus);
        manager.addTransaction(groceries);
        manager.addTransaction(rent);
        manager.addTransaction(insurance);
        manager.addTransaction(fuel);
    }

    @Test
    public void testGetIncomeOnlyReturnsIncome() {
        ArrayList<Transaction> result = manager.getIncome();
        assertEquals(2, result.size());
        assertTrue(result.contains(salary));
        assertTrue(result.contains(bonus));
    }

    @Test
    public void testGetExpenseOnlyReturnsExpense() {
        ArrayList<Transaction> result = manager.getExpense();
        assertEquals(4, result.size());
        assertTrue(result.contains(groceries));
        assertTrue(result.contains(rent));
        assertTrue(result.contains(insurance));
        assertTrue(result.contains(fuel));
    }

    @Test
    public void testWhenGetIncomeAndManagerListIsEmpty() {
        assertTrue(new TransactionManager().getIncome().isEmpty());
    }

    @Test
    public void testGetIncomeDoesNotModifyMasterList() {
        ArrayList<Transaction> result = manager.getIncome();
        result.clear();
        assertEquals(6, manager.getTransactions().size());
    }

    @Test
    public void testGetAnnualTotalIsNet() {
        assertEquals(8550.00, manager.getAnnualTotal(2026), 0.0001);
    }

    @Test
    public void testGetAnnualTotalIgnoresOtherYears() {
        assertEquals(1500, manager.getAnnualTotal(2025), 0.0001);
    }

    @Test
    public void testGetAnnualTotalWithNoTransactionsIsZero() {
        assertEquals(0.0, manager.getAnnualTotal(2013));
    }

    @Test
    public void testGetMontlyTotalIsNet() {
        assertEquals(10000.0, manager.getMonthylTotal(YearMonth.of(2026, 3)), 0.0001);
    }

    @Test
    public void testGetMonthlyTotalCanBeNegative() {
        assertEquals(-1000, manager.getMonthylTotal(YearMonth.of(2026, 10)), 0.0001);
    }

    @Test
    public void testGetMonthlyTotalWithNoTransactionsIsZero() {
        assertEquals(0.0, manager.getMonthylTotal(YearMonth.of(2026, 6)), 0.0001);
    }

    @Test
    public void testGetTotalByCategoryReturnsAmountOfEachTransactionInCategory() {
        ArrayList<Double> result = manager.getTotalByCategory(Category.TRANSPORTATION);
        assertEquals(1, result.size());
        assertEquals(50.0, result.get(0), 0.0001);
    }

    @Test
    public void testGetTotalByCategoryIsEmptyWhenManagerIsEmpty() {
        assertTrue(new TransactionManager().getTotalByCategory(Category.PAYCHECK).isEmpty());
    }

    @Test
    public void testCalculatePercentageByCategoryIsPercentOfTotalExpenses() {
        ArrayList<Double> result = manager.calculatePercentageByCategory(Category.HOUSING);
        assertEquals(1, result.size());
        assertEquals(66.66666667, result.get(0), 0.0001);
    }

    @Test
    public void testCalculatePercentageByCategoryIsOneEntryPerMatchingTransaction() {
        ArrayList<Double> result = manager.calculatePercentageByCategory(Category.PAYCHECK, TypeOfTransaction.INCOME);
        assertEquals(2, result.size());
        assertEquals(86.95652173913044, result.get(0), 0.0001);
        assertEquals(13.043478260869565, result.get(1), 0.0001);
    }

    @Test
    public void testCalculatePercentageByCategoryReturnsAnEmptyListInsteadOfDividingByZero() {
        TransactionManager empty = new TransactionManager();
        assertTrue(empty.calculatePercentageByCategory(Category.TRANSPORTATION).isEmpty());
    }

    @Test
    public void testSortByTypeAndCategoryMovesMatchesToTheFront() {
        manager.sortByTypeAndCategory(TypeOfTransaction.EXPENSE, Category.HOUSING);
        ArrayList<Transaction> list = new ArrayList<>(manager.getTransactions());
        assertSame(rent, list.get(0));
    }

    @Test
    public void testSortByTypeAndCategoryKeepsRelativeOrder() {
        manager.sortByTypeAndCategory(TypeOfTransaction.EXPENSE, Category.HOUSING);
        ArrayList<Transaction> list = new ArrayList<>(manager.getTransactions());
        assertSame(rent, list.get(0));
        assertSame(salary, list.get(1));
        assertSame(bonus, list.get(2));
        assertSame(groceries, list.get(3));
        assertSame(insurance, list.get(4));
        assertSame(fuel, list.get(5));
    }

    @Test
    public void testSortByTypeAndCategoryMultipleMatches() {
        manager.sortByTypeAndCategory(TypeOfTransaction.INCOME, Category.PAYCHECK);
        ArrayList<Transaction> list = new ArrayList<>(manager.getTransactions());
        assertSame(salary, list.get(0));
        assertSame(bonus, list.get(1));
    }

    @Test
    public void testSortByTypeAndCategoryDoesNotAddOrRemoveTransactions() {
        manager.sortByTypeAndCategory(TypeOfTransaction.INCOME, Category.HOUSING);
        assertEquals(6, manager.getTransactions().size());
    }

    @Test
    public void testSortByTypeAndCategoryWithNoMatchesLeavesTheListTheSame() {
        manager.sortByTypeAndCategory(TypeOfTransaction.EXPENSE, Category.SIDE_HUSTLE);
        ArrayList<Transaction> list = new ArrayList<>(manager.getTransactions());
        assertSame(salary, list.get(0));
        assertSame(bonus, list.get(1));
        assertSame(groceries, list.get(2));
        assertSame(rent, list.get(3));
        assertSame(insurance, list.get(4));
        assertSame(fuel, list.get(5));
    }
}
