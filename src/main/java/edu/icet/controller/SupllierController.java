package edu.icet.controller;

import edu.icet.model.Supplier;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class SupllierController {

    static ObservableList<Supplier> supplierList = FXCollections.observableArrayList();

    @FXML
    private TableColumn<?, ?> colSupplierAddress;

    @FXML
    private TableColumn<?, ?> colSupplierCity;

    @FXML
    private TableColumn<?, ?> colSupplierCompany;

    @FXML
    private TableColumn<?, ?> colSupplierEmail;

    @FXML
    private TableColumn<?, ?> colSupplierID;

    @FXML
    private TableColumn<?, ?> colSupplierName;

    @FXML
    private TableColumn<?, ?> colSupplierPhone;

    @FXML
    private TableColumn<?, ?> colSupplierPostalCode;

    @FXML
    private TableColumn<?, ?> colSupplierProvince;

    @FXML
    private TableView<Supplier> tblSupplierDetails;

    @FXML
    private TextField txtSupplierAdddress;

    @FXML
    private TextField txtSupplierCity;

    @FXML
    private TextField txtSupplierCompany;

    @FXML
    private TextField txtSupplierEmail;

    @FXML
    private TextField txtSupplierName;

    @FXML
    private TextField txtSupplierPhone;

    @FXML
    private TextField txtSupplierPostalCode;

    @FXML
    private TextField txtSupplierProvince;

    @FXML
    void initialize() {
        colSupplierID.setCellValueFactory(new PropertyValueFactory<>("supplierID"));
        colSupplierName.setCellValueFactory(new PropertyValueFactory<>("supplierName"));
        colSupplierCompany.setCellValueFactory(new PropertyValueFactory<>("companyName"));
        colSupplierAddress.setCellValueFactory(new PropertyValueFactory<>("address"));
        colSupplierCity.setCellValueFactory(new PropertyValueFactory<>("city"));
        colSupplierProvince.setCellValueFactory(new PropertyValueFactory<>("province"));
        colSupplierPostalCode.setCellValueFactory(new PropertyValueFactory<>("postalCode"));
        colSupplierPhone.setCellValueFactory(new PropertyValueFactory<>("phone"));
        colSupplierEmail.setCellValueFactory(new PropertyValueFactory<>("email"));

        tblSupplierDetails.setItems(supplierList);

        tblSupplierDetails.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            txtSupplierName.setText(newSelection.getSupplierName());
            txtSupplierCompany.setText(newSelection.getCompanyName());
            txtSupplierAdddress.setText(newSelection.getAddress());
            txtSupplierCity.setText(newSelection.getCity());
            txtSupplierProvince.setText(newSelection.getProvince());
            txtSupplierPostalCode.setText(newSelection.getPostalCode());
            txtSupplierPhone.setText(newSelection.getPhone());
            txtSupplierEmail.setText(newSelection.getEmail());
        });
    }

    @FXML
    void btnAddONAction(ActionEvent event) {
        String id = String.format("S%04d", supplierList.size() + 1);
        String name = txtSupplierName.getText();
        String company = txtSupplierCompany.getText();
        String address = txtSupplierAdddress.getText();
        String city = txtSupplierCity.getText();
        String province = txtSupplierProvince.getText();
        String postalCode = txtSupplierPostalCode.getText();
        String phone = txtSupplierPhone.getText();
        String email = txtSupplierEmail.getText();
    }

    @FXML
    void btnClearONAction(ActionEvent event) {
        clearTextFields();
    }

    @FXML
    void btnDeleteONAction(ActionEvent event) {
        int supplier  = tblSupplierDetails.getSelectionModel().getSelectedIndex();
        clearTextFields();
    }

    @FXML
    void btnUpdateONAction(ActionEvent event) {
        Supplier supplier = tblSupplierDetails.getSelectionModel().getSelectedItem();

        supplier.setSupplierName(txtSupplierName.getText());
        supplier.setCompanyName(txtSupplierCompany.getText());
        supplier.setAddress(txtSupplierAdddress.getText());
        supplier.setCity(txtSupplierCity.getText());
        supplier.setProvince(txtSupplierProvince.getText());
        supplier.setPostalCode(txtSupplierPostalCode.getText());
        supplier.setPhone(txtSupplierPhone.getText());
        supplier.setEmail(txtSupplierEmail.getText());
        tblSupplierDetails.refresh();
    }

    void clearTextFields() {
        txtSupplierName.clear();
        txtSupplierCompany.clear();
        txtSupplierAdddress.clear();
        txtSupplierCity.clear();
        txtSupplierProvince.clear();
        txtSupplierPostalCode.clear();
        txtSupplierPhone.clear();
        txtSupplierEmail.clear();
    }
}
