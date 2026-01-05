package edu.icet.controller;

import edu.icet.model.Customer;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class CustomerController {

    static ObservableList<Customer> customerObservableList = FXCollections.observableArrayList();

    @FXML
    private ComboBox<String> titleCombo;

    @FXML
    private DatePicker DOB;

    @FXML
    private TextField txtAddress;

    @FXML
    private TextField txtCity;

    @FXML
    private TextField txtName;

    @FXML
    private TextField txtPostalCode;

    @FXML
    private TextField txtProvince;

    @FXML
    private TextField txtSalary;

    @FXML
    private TableView<Customer> tblCustomerDetails;

    @FXML
    private TableColumn<?,?> colID;

    @FXML
    private TableColumn<?,?> colName;

    @FXML
    private TableColumn<?,?> colDOB;

    @FXML
    private TableColumn<?,?> colSalary;

    @FXML
    private TableColumn<?,?> colAddress;

    @FXML
    private TableColumn<?,?> colCity;

    @FXML
    private TableColumn<?,?> colProvince;

    @FXML
    private TableColumn<?,?> colPostalCode;

    @FXML
    void initialize() {
        titleCombo.setItems(FXCollections.observableArrayList("Mr.", "Mrs.", "Miss."));

        colID.setCellValueFactory(new PropertyValueFactory<>("custID"));
        colName.setCellValueFactory(new PropertyValueFactory<>("customerName"));
        colDOB.setCellValueFactory(new PropertyValueFactory<>("DOB"));
        colSalary.setCellValueFactory(new PropertyValueFactory<>("salary"));
        colAddress.setCellValueFactory(new PropertyValueFactory<>("address"));
        colCity.setCellValueFactory(new PropertyValueFactory<>("city"));
        colProvince.setCellValueFactory(new PropertyValueFactory<>("province"));
        colPostalCode.setCellValueFactory(new PropertyValueFactory<>("postalCode"));

        tblCustomerDetails.setItems(customerObservableList);

        tblCustomerDetails.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {

            titleCombo.setValue(newSelection.getTitle());
            txtName.setText(newSelection.getCustomerName());
            DOB.setValue(LocalDate.parse(newSelection.getDOB()));
            txtSalary.setText(String.valueOf(newSelection.getSalary()));
            txtAddress.setText(newSelection.getAddress());
            txtCity.setText(newSelection.getCity());
            txtProvince.setText(newSelection.getProvince());
            txtPostalCode.setText(newSelection.getPostalCode());

        });

    }

    @FXML
    void btnAddONAction(ActionEvent event) {
        String custID = String.format("C%04d",customerObservableList.size()+1);
        String title = titleCombo.getValue();
        String Name = txtName.getText();
        String BirthDay = DOB.getValue().toString();
        Double salary = Double.parseDouble(txtSalary.getText());
        String address = txtAddress.getText();
        String city = txtCity.getText();
        String province = txtProvince.getText();
        String postalCode = txtPostalCode.getText();

        customerObservableList.add(new Customer(custID,title,Name,BirthDay,salary,address,city,province,postalCode));
        clearTextFields();

    }

    @FXML
    void btnClearONAction(ActionEvent event) {
        clearTextFields();
    }

    @FXML
    void btnDeleteONAction(ActionEvent event) {
        int index =  tblCustomerDetails.getSelectionModel().getSelectedIndex();
        customerObservableList.remove(index);
    }

    @FXML
    void btnUpdateONAction(ActionEvent event) {
        Customer selectedCustomer = tblCustomerDetails.getSelectionModel().getSelectedItem();
        selectedCustomer.setTitle(titleCombo.getValue());
        selectedCustomer.setCustomerName(txtName.getText());
        selectedCustomer.setDOB(DOB.getValue().toString());
        selectedCustomer.setSalary(Double.parseDouble(txtSalary.getText()));
        selectedCustomer.setAddress(txtAddress.getText());
        selectedCustomer.setCity(txtCity.getText());
        selectedCustomer.setProvince(txtProvince.getText());

    }

    @FXML
    void clearTextFields() {
        titleCombo.setValue(null);
        txtName.clear();
        DOB.setValue(null);
        txtSalary.clear();
        txtAddress.clear();
        txtCity.clear();
        txtProvince.clear();
        txtPostalCode.clear();
    }

}
