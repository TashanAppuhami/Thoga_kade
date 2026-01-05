package edu.icet.controller;

import edu.icet.model.Employee;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class EmployeeController {

    static ObservableList<Employee> employeeList = FXCollections.observableArrayList();

    @FXML
    private DatePicker DateEmployeeDOB;

    @FXML
    private DatePicker EmployeeJoinedDate;

    @FXML
    private TableColumn<?, ?> colEmployeeAddress;

    @FXML
    private TableColumn<?, ?> colEmployeeDOB;

    @FXML
    private TableColumn<?, ?> colEmployeeID;

    @FXML
    private TableColumn<?, ?> colEmployeeJoinedDate;

    @FXML
    private TableColumn<?, ?> colEmployeeNIC;

    @FXML
    private TableColumn<?, ?> colEmployeeName;

    @FXML
    private TableColumn<?, ?> colEmployeePhone;

    @FXML
    private TableColumn<?, ?> colEmployeePosition;

    @FXML
    private TableColumn<?, ?> colEmployeeSalary;

    @FXML
    private TableColumn<?, ?> colEmployeeStatus;

    @FXML
    private TableView<Employee> tblEmployeeDetails;

    @FXML
    private TextField txtEmployeeAddresss;

    @FXML
    private TextField txtEmployeeNIC;

    @FXML
    private TextField txtEmployeeName;

    @FXML
    private TextField txtEmployeePhone;

    @FXML
    private TextField txtEmployeePosition;

    @FXML
    private TextField txtEmployeeSalary;

    @FXML
    private TextField txtEmployeeStatus;

    @FXML
    void initialize() {

        colEmployeeID.setCellValueFactory(new PropertyValueFactory<>("employeeID"));
        colEmployeeName.setCellValueFactory(new PropertyValueFactory<>("employeeName"));
        colEmployeeNIC.setCellValueFactory(new PropertyValueFactory<>("employeeNIC"));
        colEmployeeAddress.setCellValueFactory(new PropertyValueFactory<>("employeeAddress"));
        colEmployeePhone.setCellValueFactory(new PropertyValueFactory<>("employeePhone"));
        colEmployeeDOB.setCellValueFactory(new PropertyValueFactory<>("employeeDOB"));
        colEmployeePosition.setCellValueFactory(new PropertyValueFactory<>("employeePosition"));
        colEmployeeJoinedDate.setCellValueFactory(new PropertyValueFactory<>("employeeJoinedDate"));
        colEmployeeSalary.setCellValueFactory(new PropertyValueFactory<>("employeeSalary"));
        colEmployeeStatus.setCellValueFactory(new PropertyValueFactory<>("employeeStatus"));

        tblEmployeeDetails.setItems(employeeList);

        tblEmployeeDetails.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {

            Employee selectedEmployee = tblEmployeeDetails.getSelectionModel().getSelectedItem();

            txtEmployeeName.setText(selectedEmployee.getEmployeeName());
            txtEmployeeNIC.setText(selectedEmployee.getEmployeeNIC());
            txtEmployeeAddresss.setText(selectedEmployee.getEmployeeAddress());
            txtEmployeePhone.setText(selectedEmployee.getEmployeePhone());
            DateEmployeeDOB.setValue(java.time.LocalDate.parse(selectedEmployee.getEmployeeDOB()));
            txtEmployeePosition.setText(selectedEmployee.getEmployeePosition());
            EmployeeJoinedDate.setValue(java.time.LocalDate.parse(selectedEmployee.getEmployeeJoinedDate()));
            txtEmployeeSalary.setText(selectedEmployee.getEmployeeSalary());
            txtEmployeeStatus.setText(selectedEmployee.getEmployeeStatus());

        });
    }

    @FXML
    void btnAddONActioin(ActionEvent event) {
        String employeeID = "E%04d" + (employeeList.size() + 1);
        String employeeName = txtEmployeeName.getText();
        String employeeNIC = txtEmployeeNIC.getText();
        String employeeAddress = txtEmployeeAddresss.getText();
        String employeePhone = txtEmployeePhone.getText();
        String employeeDOB = DateEmployeeDOB.getValue().toString();
        String employeePosition = txtEmployeePosition.getText();
        String employeeJoinedDate = EmployeeJoinedDate.getValue().toString();
        String employeeSalary = txtEmployeeSalary.getText();
        String employeeStatus = txtEmployeeStatus.getText();

        employeeList.add(new Employee(employeeID, employeeName, employeeNIC, employeeAddress, employeePhone, employeeDOB, employeePosition, employeeJoinedDate, employeeSalary, employeeStatus));

    }

    @FXML
    void btnClearONActioin(ActionEvent event) {
        clearTextFields();
    }

    @FXML
    void btnDeleteONActioin(ActionEvent event) {
        int index = tblEmployeeDetails.getSelectionModel().getSelectedIndex();
        employeeList.remove(index);
        clearTextFields();
    }

    @FXML
    void btnUpdateONActioin(ActionEvent event) {
        Employee selectedEmployee = tblEmployeeDetails.getSelectionModel().getSelectedItem();

        selectedEmployee.setEmployeeName(txtEmployeeName.getText());
        selectedEmployee.setEmployeeNIC(txtEmployeeNIC.getText());
        selectedEmployee.setEmployeeAddress(txtEmployeeAddresss.getText());
        selectedEmployee.setEmployeePhone(txtEmployeePhone.getText());
        selectedEmployee.setEmployeeDOB(DateEmployeeDOB.getValue().toString());
        selectedEmployee.setEmployeePosition(txtEmployeePosition.getText());
        selectedEmployee.setEmployeeJoinedDate(EmployeeJoinedDate.getValue().toString());
        selectedEmployee.setEmployeeSalary(txtEmployeeSalary.getText());
        selectedEmployee.setEmployeeStatus(txtEmployeeStatus.getText());
    }

    void clearTextFields() {
        txtEmployeeName.clear();
        txtEmployeeNIC.clear();
        txtEmployeeAddresss.clear();
        txtEmployeePhone.clear();
        DateEmployeeDOB.setValue(null);
        txtEmployeePosition.clear();
        EmployeeJoinedDate.setValue(null);
        txtEmployeeSalary.clear();
        txtEmployeeStatus.clear();
    }

}
