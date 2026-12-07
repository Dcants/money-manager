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
 * Window the for ViewBreakdown
 * Breaks down transactions by category, and displays them on a pie chart
 * The type of transaction and recurrence can be specified.
 * @author Andrew Sgubin
 * @version 1.0
 */
public class ViewBreakdownWindow {

	@FXML
	public void initialize() {
		this.TypeCmb.getItems().addAll(TypeOfTransaction.values());
		this.monthCmb.getItems().addAll(Month.values());
		int currentYear = Year.now().getValue();
        for (int year = currentYear; year >= currentYear - 5; year--) {
            this.yearCmb.getItems().add(year);
        }

	}
	
	private ViewBreakdownWindowViewModel viewBreakdownWindowViewModel;
	
	private TransactionManager manager;
	
	
	@FXML
    private ComboBox<TypeOfTransaction> TypeCmb;

    @FXML
    private Button backBtn;

    @FXML
    private PieChart pieChart;

    @FXML
    private ComboBox<Integer> yearCmb;
    
    @FXML
    private ComboBox<Month> monthCmb;

    @FXML
    void OnBackBtn_Click(ActionEvent event) {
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
    void TypeChanged(ActionEvent event) {
    	if (this.viewBreakdownWindowViewModel != null) {
    		this.viewBreakdownWindowViewModel.setTypeOfTransaction(this.TypeCmb.getValue());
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
    	TypeOfTransaction selectedType = this.TypeCmb.getValue();
    	this.pieChart.setTitle(selectedType != null ? selectedType + " Breakdown" : "All Transactions Breakdown");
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
			
		 this.TypeCmb.setValue(TypeOfTransaction.EXPENSE);
	 	 this.viewBreakdownWindowViewModel.setTypeOfTransaction(TypeOfTransaction.EXPENSE);
	 	 this.updateBreakdown();
	}


}
