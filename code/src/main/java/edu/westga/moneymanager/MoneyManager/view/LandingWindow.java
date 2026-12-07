package edu.westga.moneymanager.MoneyManager.view;

import java.io.IOException;

import edu.westga.moneymanager.MoneyManager.model.TransactionManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Code behind class for the LandingWindow fxml file, the home page the user
 * sees after logging in.
 * 
 * @author Demetrius McCants
 * @version 1.0
 */
public class LandingWindow {
	private TransactionManager manager;

	/**
	 * Gives this window the transaction manager shared by all of the windows. Call
	 * this right after loading the fxml file.
	 * 
	 * @param manager the shared transaction manager.
	 * @precondition manager cannot be null.
	 * @postcondition the manager is passed along to the windows opened from here.
	 */
	public void setTransactionManager(TransactionManager manager) {
		if (manager == null) {
			throw new IllegalArgumentException("Manager cannot be null.");
		}
		this.manager = manager;
	}

	/**
	 * Takes the user to the LogWindow when the user presses the 'View Log' button.
	 * 
	 * @param event the user clicking the button.
	 * @precondition none.
	 * @postcondition the LogWindow is shown.
	 */
	@FXML
	public void handleViewLog(ActionEvent event) {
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

	/**
	 * Will take the user to the breakdown window when the user presses the 'View
	 * Breakdown' button. The breakdown window is not built yet, so this does
	 * nothing for now. To hook it up, load the breakdown fxml file here and pass
	 * this.manager to its controller, the same way handleViewLog does.
	 * 
	 * @param event the user clicking the button.
	 * @precondition none.
	 * @postcondition none.
	 */
	@FXML
	public void handleViewBreakdown(ActionEvent event) {
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("ViewBreakdownWindow.fxml"));
			Parent root = loader.load();
			ViewBreakdownWindow breakdown = loader.getController();
			breakdown.setTransactionManager(this.manager);

			Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
			currentStage.setScene(new Scene(root));
		} catch (IOException theException) {
			theException.printStackTrace();
		}
	}

	/**
	 * Logs the user out and takes them back to the LoginWindow when the user
	 * presses the 'Log Out' button.
	 * 
	 * @param event the user clicking the button.
	 * @precondition none.
	 * @postcondition the LoginWindow is shown; the transactions are kept for the
	 *                next login.
	 */
	@FXML
	public void handleLogOut(ActionEvent event) {
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("LoginWindow.fxml"));
			Parent root = loader.load();
			LoginWindow loginWindow = loader.getController();
			loginWindow.setTransactionManager(this.manager);

			Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
			currentStage.setScene(new Scene(root));
		} catch (IOException theException) {
			theException.printStackTrace();
		}
	}

}