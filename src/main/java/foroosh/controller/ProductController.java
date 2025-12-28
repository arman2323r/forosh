package foroosh.controller;

import foroosh.model.bl.ProductBl;
import foroosh.model.entity.Product;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class ProductController implements Initializable {
    @FXML
    private TextField txtId, txtName, txtBrand, txtSerialnumber, txtDescription, txtPrice, txtQuantity;

    @FXML
    private Button btnSave , btnEdit , btnRemove;

    @FXML
    private TableColumn<Product, Long> clmId;

    @FXML
    private TableColumn<Product, String> clmName, clmBrand, clmSerialnumber, clmPrice, clmQuantity;

    @FXML
    private TableView<Product> tvProduct;
    

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        try {
            showProductsOnTable(ProductBl.getInstance().findAll());
        }
        catch (Exception e) {

        }


        btnSave.setOnAction(event -> {
            try {
                Product product = new Product();
                product.setName(txtName.getText());
                product.setBrand(txtBrand.getText());
                product.setSerialNumber(txtSerialnumber.getText());
                product.setDescription(txtDescription.getText());
                product.setPrice(Double.valueOf(txtPrice.getText()));
                product.setQuantity(Integer.parseInt(txtQuantity.getText()));
                ProductBl.getInstance().save(product);
                new Alert(Alert.AlertType.INFORMATION, "PRODUCT Saved").show();
                showProductsOnTable(ProductBl.getInstance().findAll());
                resetform();
            } catch (Exception e) {
                new Alert(Alert.AlertType.ERROR, e.getMessage(), ButtonType.OK).show();

            }
        });

        btnEdit.setOnAction(event -> {
            try {
                Product product = new Product();
                product.setId(Long.parseLong(txtId.getText()));
                product.setName(txtName.getText());
                product.setBrand(txtBrand.getText());
                product.setSerialNumber(txtSerialnumber.getText());
                product.setDescription(txtDescription.getText());
                product.setPrice(Double.valueOf(txtPrice.getText()));
                product.setQuantity(Integer.parseInt(txtQuantity.getText()));
                ProductBl.getInstance().update(product);
                new Alert(Alert.AlertType.INFORMATION, "Product edited").show();
                showProductsOnTable(ProductBl.getInstance().findAll());
                resetform();
            } catch (Exception e) {
                new Alert(Alert.AlertType.ERROR, e.getMessage(), ButtonType.OK).show();

            }
        });

        btnRemove.setOnAction(event -> {
            try {
               ProductBl.getInstance().deleteById(Long.parseLong(txtId.getText()));
                new Alert(Alert.AlertType.INFORMATION, "Product delted").show();
                showProductsOnTable(ProductBl.getInstance().findAll());
                resetform();
            } catch (Exception e) {
                new Alert(Alert.AlertType.ERROR, e.getMessage(), ButtonType.OK).show();

            }
        });

        tvProduct.setOnMouseReleased(event -> {
            Product selectedProduct = tvProduct.getSelectionModel().getSelectedItem();
            txtId.setText(selectedProduct.getId().toString());
            txtName.setText(selectedProduct.getName());
            txtBrand.setText(selectedProduct.getBrand());
            txtSerialnumber.setText(selectedProduct.getSerialNumber().toString());
            txtPrice.setText(String.valueOf(selectedProduct.getPrice()));
            txtQuantity.setText(String.valueOf(selectedProduct.getQuantity()));
            txtDescription.setText(String.valueOf(selectedProduct.getDescription()));

        });


    }

    private void resetform () {
        txtId.clear();
        txtName.clear();
        txtBrand.clear();
        txtSerialnumber.clear();
        txtDescription.clear();
        txtPrice.clear();
        txtQuantity.clear();
        txtDescription.clear();


    }


    private void showProductsOnTable(List<Product> products) {
        ObservableList<Product> productObservableList = FXCollections.observableList(products);

        clmId.setCellValueFactory(new PropertyValueFactory<>("id"));
        clmName.setCellValueFactory(new PropertyValueFactory<>("name"));
        clmBrand.setCellValueFactory(new PropertyValueFactory<>("brand"));
        clmSerialnumber.setCellValueFactory(new PropertyValueFactory<>("serialNumber"));
       clmPrice.setCellValueFactory(new PropertyValueFactory<>("price"));
       clmQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));


        tvProduct.setItems(productObservableList);
        tvProduct.refresh();
    }

}
