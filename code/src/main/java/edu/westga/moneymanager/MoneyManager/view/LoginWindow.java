package edu.westga.moneymanager.MoneyManager.view;

import java.io.IOException;

import edu.westga.moneymanager.MoneyManager.model.TransactionManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

/**
 * Code behind class for the LoginWindow fxml file.
 * 
 * @author Demetrius McCants
 * @version 1.1
 */
public class LoginWindow {

	@FXML
	private TextField usernameInput;
	@FXML
	private PasswordField passwordInput;
	@FXML
	private Label errorLabel;

	private TransactionManager manager;

	/**
	 * Gives this window the transaction manager shared by all of the windows. Call
	 * this right after loading the fxml file.
	 * 
	 * @param manager the shared transaction manager.
	 * @precondition manager cannot be null.
	 * @postcondition the manager is passed along to the landing page on login.
	 */
	public void setTransactionManager(TransactionManager manager) {
		if (manager == null) {
			throw new IllegalArgumentException("Manager cannot be null.");
		}
		this.manager = manager;
	}

	/**
	 * Verifies the credentials then sends the user to the LandingWindow page once
	 * confirmed.
	 * 
	 * @param event the use clicking the login button.
	 * @precondition none.
	 * @postcondition the user is either told to try again or sent to the next page.
	 */
	public void handleLogin(ActionEvent event) {
		String username = this.usernameInput.getText();
		String password = this.passwordInput.getText();

		if (username.equals("admin") && password.equals("password123")) {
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
		} else {
			this.errorLabel.setText("Invalid credentials. Try again.");
		}
	}
}