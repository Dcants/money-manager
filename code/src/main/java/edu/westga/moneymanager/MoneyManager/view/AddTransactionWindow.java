package edu.westga.moneymanager.MoneyManager.view;

import java.io.IOException;

import edu.westga.moneymanager.MoneyManager.model.Category;
import edu.westga.moneymanager.MoneyManager.model.Recurrence;
import edu.westga.moneymanager.MoneyManager.model.Transaction;
import edu.westga.moneymanager.MoneyManager.model.TransactionManager;
import edu.westga.moneymanager.MoneyManager.model.TypeOfTransaction;
import edu.westga.moneymanager.MoneyManager.viewmodel.AddTransactionViewModel;
import javafx.animation.PauseTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.util.Duration;

/**
 * Code behind class for the AddTransactionWindow fxml file, where the user adds
 * incomes and expenses to the log.
 * 
 * @author Demetrius McCants
 * @version 1.0
 */
public class AddTransactionWindow {
	private static final Duration SUCCESS_MESSAGE_TIME = Duration.seconds(3);

	@FXML
	private TextField amountInput;
	@FXML
	private TextField itemInput;
	@FXML
	private ComboBox<TypeOfTransaction> typeComboBox;
	@FXML
	private ComboBox<Category> categoryComboBox;
	@FXML
	private ComboBox<Recurrence> recurrenceComboBox;
	@FXML
	private Label feedbackLabel;

	private TransactionManager manager;
	private AddTransactionViewModel viewModel;
	private PauseTransition successMessageTimer;

	/**
	 * Fills the drop downs and sets up the feedback label.
	 * 
	 * @precondition none.
	 * @postcondition the drop downs hold every type, category, and recurrence, and
	 *                recurrence defaults to one time.
	 */
	@FXML
	public void initialize() {
		this.typeComboBox.getItems().setAll(TypeOfTransaction.values());
		this.typeComboBox.setConverter(DisplayFormat.enumConverter(TypeOfTransaction.class));

		this.categoryComboBox.getItems().setAll(Category.values());
		this.categoryComboBox.setConverter(DisplayFormat.enumConverter(Category.class));

		this.recurrenceComboBox.getItems().setAll(Recurrence.values());
		this.recurrenceComboBox.setConverter(DisplayFormat.enumConverter(Recurrence.class));
		this.recurrenceComboBox.setValue(Recurrence.ONE_TIME);

		this.successMessageTimer = new PauseTransition(SUCCESS_MESSAGE_TIME);
		this.successMessageTimer.setOnFinished(event -> this.feedbackLabel.setText(""));
	}

	/**
	 * Gives this window the transaction manager shared by all of the windows. Call
	 * this right after loading the fxml file.
	 * 
	 * @param manager the shared transaction manager.
	 * @precondition manager cannot be null.
	 * @postcondition transactions added in this window go to the manager.
	 */
	public void setTransactionManager(TransactionManager manager) {
		this.viewModel = new AddTransactionViewModel(manager);
		this.manager = manager;
	}

	/**
	 * Adds the transaction when the user presses the 'Submit' button, then shows a
	 * green message if it was added or a red message saying what to fix.
	 * 
	 * @param event the user clicking the button.
	 * @precondition none.
	 * @postcondition the transaction is added and the amount and item are cleared
	 *                so another one can be entered, or nothing is added and the
	 *                user is told why.
	 */
	@FXML
	public void handleSubmit(ActionEvent event) {
		try {
			Transaction added = this.viewModel.addTransaction(this.amountInput.getText(), this.itemInput.getText(),
					this.typeComboBox.getValue(), this.categoryComboBox.getValue(), this.recurrenceComboBox.getValue());

			this.showSuccess("Transaction added: " + added.getItem() + " ("
					+ DisplayFormat.formatMoney(added.getAmount()) + ")");
			this.amountInput.clear();
			this.itemInput.clear();
			this.amountInput.requestFocus();

		} catch (IllegalArgumentException error) {
			this.showError(error.getMessage());
		}
	}

	/**
	 * Takes the user back to the LogWindow when the user presses the 'Back' button.
	 * 
	 * @param event the user clicking the button.
	 * @precondition none.
	 * @postcondition the LogWindow is shown with every transaction added so far.
	 */
	@FXML
	public void handleBack(ActionEvent event) {
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("LogWindow.fxml"));
			Parent root = loader.load();
			LogWindow logWindow = loader.getController();
			logWindow.setTransactionManager(this.manager);

			Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
			currentStage.setScene(new Scene(root));
		} catch (IOException theException) {
			theException.printStackTrace();
		}
	}

	private void showSuccess(String message) {
		this.feedbackLabel.setTextFill(Color.GREEN);
		this.feedbackLabel.setText(message);
		this.successMessageTimer.playFromStart();
	}

	private void showError(String message) {
		this.successMessageTimer.stop();
		this.feedbackLabel.setTextFill(Color.RED);
		this.feedbackLabel.setText(message);
	}

}