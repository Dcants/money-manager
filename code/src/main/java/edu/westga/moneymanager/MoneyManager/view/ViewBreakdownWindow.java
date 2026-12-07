package edu.westga.moneymanager.MoneyManager.view;

import java.io.IOException;
import java.time.Month;
import java.time.Year;
import edu.westga.moneymanager.MoneyManager.model.TransactionManager;
import edu.westga.moneymanager.MoneyManager.model.TypeOfTransaction;
import edu.westga.moneymanager.MoneyManager.viewmodel.ViewBreakdownWindowViewModel;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.stage.Stage;

/**
 * Window the for ViewBreakdown Breaks down transactions by category, and
 * displays them on a pie chart The type of transaction and recurrence can be
 * specified.
 * 
 * @author Andrew Sgubin
 * @version 1.0
 */
public class ViewBreakdownWindow {

	private ViewBreakdownWindowViewModel viewBreakdownWindowViewModel;

	private TransactionManager manager;

	@FXML
	private ComboBox<TypeOfTransaction> typeCmb;

	@FXML
	private Button backBtn;

	@FXML
	private PieChart pieChart;

	@FXML
	private ComboBox<Integer> yearCmb;

	@FXML
	private ComboBox<Month> monthCmb;

	/**
	 * initializes the view breakdown window
	 * 
	 * @precondition none
	 */
	@FXML
	public void initialize() {
		this.typeCmb.getItems().addAll(TypeOfTransaction.values());
		this.monthCmb.getItems().addAll(Month.values());
		int currentYear = Year.now().getValue();
		for (int year = currentYear; year >= currentYear - 5; year--) {
			this.yearCmb.getItems().add(year);
		}

	}

	@FXML
	void onBackBtnClick(ActionEvent event) {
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

	@FXML
	void typeChanged(ActionEvent event) {
		if (this.viewBreakdownWindowViewModel != null) {
			this.viewBreakdownWindowViewModel.setTypeOfTransaction(this.typeCmb.getValue());
			this.updateBreakdown();
		}
	}

	@FXML
	void monthChanged(ActionEvent event) {
		if (this.viewBreakdownWindowViewModel != null) {
			this.viewBreakdownWindowViewModel.setMonth(this.monthCmb.getValue());
			this.updateBreakdown();
		}
	}

	@FXML
	void yearChanged(ActionEvent event) {
		if (this.viewBreakdownWindowViewModel != null) {
			this.viewBreakdownWindowViewModel.setYear(this.yearCmb.getValue());
			this.updateBreakdown();
		}
	}

	private void updateBreakdown() {
		this.pieChart.setData(this.viewBreakdownWindowViewModel.getCategoryBreakdownData());
		TypeOfTransaction selectedType = this.typeCmb.getValue();
		String title = "All Transactions Breakdown";
		if (selectedType != null) {
			title = selectedType + " Breakdown";
		}
		this.pieChart.setTitle(title);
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
		this.viewBreakdownWindowViewModel = new ViewBreakdownWindowViewModel(manager);
		this.manager = manager;

		this.typeCmb.setValue(TypeOfTransaction.EXPENSE);
		this.viewBreakdownWindowViewModel.setTypeOfTransaction(TypeOfTransaction.EXPENSE);
		this.updateBreakdown();
	}

}
