package edu.westga.moneymanager.MoneyManager.view;

import java.io.IOException;

import java.time.LocalDateTime;
import java.util.function.Function;

import edu.westga.moneymanager.MoneyManager.model.Category;
import edu.westga.moneymanager.MoneyManager.model.Recurrence;
import edu.westga.moneymanager.MoneyManager.model.Transaction;
import edu.westga.moneymanager.MoneyManager.model.TransactionManager;
import edu.westga.moneymanager.MoneyManager.model.TypeOfTransaction;
import edu.westga.moneymanager.MoneyManager.viewmodel.LogWindowViewModel;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

/**
 * Provides the view for the log of transactions.
 * 
 * @author Demetrius McCants
 * @version 1.1
 */
public class LogWindow {
	@FXML
	private TableView<Transaction> logTable;
	@FXML
	private TableColumn<Transaction, LocalDateTime> dateColumn;
	@FXML
	private TableColumn<Transaction, String> itemColumn;
	@FXML
	private TableColumn<Transaction, Double> amountColumn;
	@FXML
	private TableColumn<Transaction, TypeOfTransaction> typeColumn;
	@FXML
	private TableColumn<Transaction, Category> categoryColumn;
	@FXML
	private TableColumn<Transaction, Recurrence> recurrenceColumn;

	private TransactionManager manager;
	private LogWindowViewModel logViewModel;

	/**
	 * Sets up what each column of the table shows.
	 * 
	 * @precondition none.
	 * @postcondition each column shows one feature of a transaction.
	 */
	@FXML
	public void initialize() {
		this.setUpColumn(this.dateColumn, Transaction::getDateTime, DisplayFormat::formatDateTime);
		this.setUpColumn(this.itemColumn, Transaction::getItem, item -> item);
		this.setUpColumn(this.amountColumn, Transaction::getAmount, DisplayFormat::formatMoney);
		this.setUpColumn(this.typeColumn, Transaction::getType, DisplayFormat::formatEnum);
		this.setUpColumn(this.categoryColumn, Transaction::getCategory, DisplayFormat::formatEnum);
		this.setUpColumn(this.recurrenceColumn, Transaction::getRecurrence, DisplayFormat::formatEnum);
	}

	/**
	 * Gives this window the transaction manager shared by all of the windows and
	 * fills the table with its transactions. Call this right after loading the fxml
	 * file.
	 * 
	 * @param manager the shared transaction manager.
	 * @precondition manager cannot be null.
	 * @postcondition the table shows every transaction in the manager.
	 */
	public void setTransactionManager(TransactionManager manager) {
		this.logViewModel = new LogWindowViewModel(manager);
		this.manager = manager;
		this.logTable.setItems(this.logViewModel.getObservableLog());
	}

	/**
	 * Takes the user to the AddTransactionWindow when the user presses the 'Add
	 * Transaction' button.
	 * 
	 * @param event the user clicking the button.
	 * @precondition none.
	 * @postcondition the AddTransactionWindow is shown.
	 */
	@FXML
	public void handleAddTransaction(ActionEvent event) {
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("AddTransactionWindow.fxml"));
			Parent root = loader.load();
			AddTransactionWindow addTransactionWindow = loader.getController();
			addTransactionWindow.setTransactionManager(this.manager);

			Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
			currentStage.setScene(new Scene(root));
		} catch (IOException theException) {
			theException.printStackTrace();
		}
	}

	/**
	 * Takes the user back to the LandingWindow when the user presses the 'Back'
	 * button.
	 * 
	 * @param event the user clicking the button.
	 * @precondition none.
	 * @postcondition the LandingWindow is shown.
	 */
	@FXML
	public void handleBack(ActionEvent event) {
		try {

			FXMLLoader loader = new FXMLLoader(getClass().getResource("LandingWindow.fxml"));
			Parent root = loader.load();
			LandingWindow landingWindow = loader.getController();
			landingWindow.setTransactionManager(this.manager);

			Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
			currentStage.setScene(new Scene(root));
		} catch (IOException theException) {
			theException.printStackTrace();			
		}
	}

	/**
	 * Makes a column show one value of each transaction. The column keeps the real
	 * value so it sorts correctly (dates by time, amounts by size) but displays it
	 * with the formatter.
	 */

	private <T> void setUpColumn(TableColumn<Transaction, T> column, Function<Transaction, T> getValue,
			Function<T, String> format) {
		column.setCellValueFactory(cellData -> new ReadOnlyObjectWrapper<T>(getValue.apply(cellData.getValue())));
		column.setCellFactory(theColumn -> new TableCell<Transaction, T>() {
			@Override
			protected void updateItem(T value, boolean empty) {
				super.updateItem(value, empty);
				if (empty || value == null) {
					this.setText(null);
				} else {
					this.setText(format.apply(value));
				}
			}
		});

	
	}

}