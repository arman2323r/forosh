package foroosh.controller;

import foroosh.model.bl.CustomerBl;
import foroosh.model.entity.City;
import foroosh.model.entity.Customer;
import foroosh.model.entity.GenderType;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;


public class CustomerController implements Initializable {
    @FXML
    private TextField txtId,txtName ,txtFamily ,txtPhonenumber;

    @FXML
    private DatePicker dpBirthdate;

    @FXML
    private Button btnSave , btnEdit , btnRemove;

    @FXML
    private TableView<Customer> tvCustomer;

    @FXML
    private TableColumn<Customer, Long> clmId;

    @FXML
    private TableColumn<Customer, String> clmName,clmFamily,clmPhonenumber;

    @FXML
   private TableColumn<Customer, String> clmBirthdate;

    @FXML
    private RadioButton rbMale,rbFemale;

    @FXML
    private ComboBox<City> cmbCity;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        for (City value : City.values()) {
            cmbCity.getItems().add(value);
        };

        cmbCity.getSelectionModel().select(0);
        try {
            showCustomersOnTable(CustomerBl.getInstance().findAll());
        }
        catch (Exception e) {
            e.printStackTrace();
        }

        btnSave.setOnAction(event -> {
            try {
                Customer customer = new Customer();
            customer.setName(txtName.getText());
            customer.setFamily(txtFamily.getText());
            customer.setPhoneNumber(txtPhonenumber.getText());
            customer.setBirthDate(dpBirthdate.getValue());
            customer.setGender(rbMale.isSelected() ? GenderType.MALE.name() : GenderType.FEMALE.name());
            customer.setCity(cmbCity.getSelectionModel().getSelectedItem().name());
            CustomerBl.getInstance().save(customer);
            new Alert(Alert.AlertType.INFORMATION, "Customer Saved").show();
            showCustomersOnTable(CustomerBl.getInstance().findAll());
                resetform();
        } catch (Exception e) {
                new Alert(Alert.AlertType.ERROR, e.getMessage(), ButtonType.OK).show();

            }
        });

        btnEdit.setOnAction(event -> {
            try {
                Customer customer = new Customer();
                customer.setId(Long.parseLong(txtId.getText()));
                customer.setName(txtName.getText());
                customer.setFamily(txtFamily.getText());
                customer.setPhoneNumber(txtPhonenumber.getText());
                customer.setBirthDate(dpBirthdate.getValue());
                customer.setGender(rbMale.isSelected() ? GenderType.MALE.name() : GenderType.FEMALE.name());
                customer.setCity(cmbCity.getSelectionModel().getSelectedItem().name());
                CustomerBl.getInstance().update(customer);
                new Alert(Alert.AlertType.INFORMATION, "Customer edited").show();
                showCustomersOnTable(CustomerBl.getInstance().findAll());
                resetform();
            } catch (Exception e) {
                new Alert(Alert.AlertType.ERROR, e.getMessage(), ButtonType.OK).show();

            }
        });

        btnRemove.setOnAction(event -> {
            try {
                CustomerBl.getInstance().deleteById(Long.parseLong(txtId.getText()));
                new Alert(Alert.AlertType.INFORMATION, "Customer delted").show();
                showCustomersOnTable(CustomerBl.getInstance().findAll());
                resetform();
            } catch (Exception e) {
                new Alert(Alert.AlertType.ERROR, e.getMessage(), ButtonType.OK).show();

            }
        });

       tvCustomer.setOnMouseReleased(event -> {
       Customer selectedCustomer = tvCustomer.getSelectionModel().getSelectedItem();
            txtId.setText(selectedCustomer.getId().toString());
            txtName.setText(selectedCustomer.getName());
            txtFamily.setText(selectedCustomer.getFamily());
            txtPhonenumber.setText(selectedCustomer.getPhoneNumber().toString());
            dpBirthdate.setValue(selectedCustomer.getBirthDate());
            cmbCity.getSelectionModel().select(City.valueOf(selectedCustomer.getCity()));
            if (selectedCustomer.getGender().equals(GenderType.MALE.name())) {
                rbMale.setSelected(true);
            } else {
                rbFemale.setSelected(true);
            }
        });


    }
    private void resetform (){
        txtId.clear();
        txtName.clear();
        txtFamily.clear();
        txtPhonenumber.clear();

    }

    private void showCustomersOnTable(List<Customer> customers) {
        ObservableList<Customer> customerObservableList = FXCollections.observableList(customers);

        clmId.setCellValueFactory(new PropertyValueFactory<>("id"));
        clmName.setCellValueFactory(new PropertyValueFactory<>("name"));
        clmFamily.setCellValueFactory(new PropertyValueFactory<>("family"));

        clmPhonenumber.setCellValueFactory(
                cellData -> new SimpleStringProperty(
                        cellData.getValue().getPhoneNumber()
                )
        );

        clmBirthdate.setCellValueFactory(
                cellData -> new SimpleStringProperty(
                        cellData.getValue().getBirthDate().toString()
                )
        );

        tvCustomer.setItems(customerObservableList);
        tvCustomer.refresh();
    }
}
