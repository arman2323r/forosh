package foroosh.controller;

import foroosh.model.bl.CustomerBl;
import foroosh.model.bl.OrderBl;
import foroosh.model.bl.ProductBl;
import foroosh.model.entity.Customer;
import foroosh.model.entity.GenderType;
import foroosh.model.entity.Order;
import foroosh.model.entity.Product;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.util.StringConverter;

import java.net.URL;
import java.time.LocalDate;
import java.util.List;
import java.util.ResourceBundle;




public class OrderController implements Initializable {
    @FXML
    private TextField txtName, txtBrand, txtPrice, txtOrderquantity, txtTotalprice;

    @FXML
    private Button btnSale;

    @FXML
    private TableView<Order> tvOrders;

    @FXML
    private TableView<Product> tvProducts;

    @FXML
    private TableColumn<Order, Long> clmorderId;

    @FXML
    private TableColumn<Order, String> clmorderCustomer, clmorderProduct, clmorderQuantity, clmorderDate;

    @FXML
    private TableColumn<Product, String> clmproductName, clmproductBrand, clmproductPrice;

    @FXML
    private ComboBox<Customer> cmbCustomer;



    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        try {
            showordersOnTable(OrderBl.getInstance().findAll());

            cmbCustomer.setConverter(new StringConverter<Customer>() {
                @Override
                public String toString(Customer customer) {
                    return customer == null ? "" : customer.getName() + " " + customer.getFamily();
                }

                @Override
                public Customer fromString(String string) {
                    return null;
                }
            });


            ObservableList<Customer> customerObservableList = FXCollections.observableList(CustomerBl.getInstance().findAll());
            cmbCustomer.setItems(customerObservableList);

        } catch (Exception exception) {
            exception.printStackTrace();
        }


        clmproductName.setCellValueFactory(new PropertyValueFactory<>("name"));
        clmproductBrand.setCellValueFactory(new PropertyValueFactory<>("brand"));
        clmproductPrice.setCellValueFactory(new PropertyValueFactory<>("price"));

        try {
            tvProducts.setItems(
                    FXCollections.observableArrayList(ProductBl.getInstance().findAll())
            );
        } catch (Exception e) {
            throw new RuntimeException(e);
        }


        tvProducts.setOnMouseReleased(event -> {
            Product selectedProduct = tvProducts.getSelectionModel().getSelectedItem();
            txtName.setText(selectedProduct.getName());
            txtBrand.setText(selectedProduct.getBrand());
            txtPrice.setText(String.valueOf(selectedProduct.getPrice()));

        });

        btnSale.setOnAction(event -> {
            try {
                Order order = new Order();
                order.setQuantity(Integer.parseInt(txtOrderquantity.getText()));
                order.setDateTime(LocalDate.now());
                order.setCustomer(cmbCustomer.getSelectionModel().getSelectedItem());
                order.setProduct(tvProducts.getSelectionModel().getSelectedItem());
                OrderBl.getInstance().save(order);
                new Alert(Alert.AlertType.INFORMATION, "SALE IS OK").show();
                showordersOnTable(OrderBl.getInstance().findAll());
                resetform();
            } catch (Exception e) {
                new Alert(Alert.AlertType.ERROR, e.getMessage(), ButtonType.OK).show();

            }
        });
    }
    private void resetform (){
        txtName.clear();
        txtBrand.clear();
        txtPrice.clear();
        txtOrderquantity.clear();
        txtTotalprice.clear();
    }

    private void showordersOnTable(List<Order> orders) {
        ObservableList<Order> orderObservableList = FXCollections.observableList(orders);

        clmorderId.setCellValueFactory(new PropertyValueFactory<>("id"));

        clmorderCustomer.setCellValueFactory(
                cellData -> new SimpleStringProperty(
                        cellData.getValue().getCustomer().getName() + " " + cellData.getValue().getCustomer().getFamily()
                )
        );

        clmorderProduct.setCellValueFactory(
                cellData -> new SimpleStringProperty(
                        cellData.getValue().getProduct().getName()
                )
        );

        clmorderDate.setCellValueFactory(
                cellData -> new SimpleStringProperty(
                        cellData.getValue().getDateTime().toString()
                )
        );
        clmorderQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));

        tvOrders.setItems(orderObservableList);
        tvOrders.refresh();

    }


}
