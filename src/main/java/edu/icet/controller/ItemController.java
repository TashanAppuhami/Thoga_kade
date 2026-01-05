package edu.icet.controller;


import edu.icet.model.Item;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class ItemController {

    static ObservableList<Item> itemList = FXCollections.observableArrayList();

    @FXML
    private TableColumn<?, ?> colDescription;

    @FXML
    private TableColumn<?, ?> colItemCode;

    @FXML
    private TableColumn<?, ?> colItemName;

    @FXML
    private TableColumn<?, ?> colItemPrice;

    @FXML
    private TableColumn<?, ?> colStockCunt;

    @FXML
    private TableView<Item> tbItemDetails;

    @FXML
    private TextField txtItemCode;

    @FXML
    private TextField txtItemCount;

    @FXML
    private TextField txtItemDesc;

    @FXML
    private TextField txtItemName;

    @FXML
    private TextField txtItemPrice;

    @FXML
    void initialize() {

        colItemCode.setCellValueFactory(new PropertyValueFactory<>("itemCode"));
        colItemName.setCellValueFactory(new PropertyValueFactory<>("itemName"));
        colDescription.setCellValueFactory(new PropertyValueFactory<>("itemDesc"));
        colItemPrice.setCellValueFactory(new PropertyValueFactory<>("itemPrice"));
        colStockCunt.setCellValueFactory(new PropertyValueFactory<>("itemCount"));

        tbItemDetails.setItems(itemList);

        tbItemDetails.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                txtItemCode.setText(newValue.getItemCode());
                txtItemName.setText(newValue.getItemName());
                txtItemDesc.setText(newValue.getItemDesc());
                txtItemPrice.setText(newValue.getItemPrice());
                txtItemCount.setText(newValue.getItemCount());
            }
        });

    }

    @FXML
    void btnAddOnAction(ActionEvent event) {
        String itemCode = txtItemCode.getText();
        String itemName = txtItemName.getText();
        String itemDesc = txtItemDesc.getText();
        String itemPrice = txtItemPrice.getText();
        String itemCount = txtItemCount.getText();

        itemList.add(new Item(itemCode, itemName, itemDesc, itemPrice, itemCount));
        clearTextFields();
    }

    @FXML
    void btnClearOnAction(ActionEvent event) {
        clearTextFields();
    }

    @FXML
    void btnDeleteOnAction(ActionEvent event) {
        int index = tbItemDetails.getSelectionModel().getSelectedIndex();
        itemList.remove(index);
        clearTextFields();
    }

    @FXML
    void btnUpdateOnAction(ActionEvent event) {
        Item selectedItem = tbItemDetails.getSelectionModel().getSelectedItem();

        selectedItem.setItemCode(txtItemCode.getText());
        selectedItem.setItemName(txtItemName.getText());
        selectedItem.setItemDesc(txtItemDesc.getText());
        selectedItem.setItemPrice(txtItemPrice.getText());
        selectedItem.setItemCount(txtItemCount.getText());
        tbItemDetails.refresh();
        clearTextFields();
    }

    void clearTextFields() {
        txtItemCode.clear();
        txtItemName.clear();
        txtItemDesc.clear();
        txtItemPrice.clear();
        txtItemCount.clear();
    }

}
