package foroosh.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuItem;
import javafx.stage.Stage;

import java.awt.*;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class Maincontroller implements Initializable {
    @FXML
    private MenuItem menuCustomer, menuProduct, menuOrder;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
            menuCustomer.setOnAction(event -> {
                try {
                    Stage stage = new Stage();
                    Scene scene = new Scene(
                            FXMLLoader.load(getClass().getResource("/view/customerform.fxml"))
                    );
                    stage.setResizable(false);
                    stage.setTitle("Customer");
                    stage.setScene(scene);
                    stage.show();

                } catch (IOException e) {
                    e.printStackTrace();
                }

            });

        menuProduct.setOnAction(event -> {
            try {
                Stage stage = new Stage();
                Scene scene = new Scene(
                        FXMLLoader.load(getClass().getResource("/view/Productform.fxml"))
                );
                stage.setResizable(false);
                stage.setTitle("Product");
                stage.setScene(scene);
                stage.show();

            } catch (IOException e) {
                e.printStackTrace();
            }

        });

        menuOrder.setOnAction(event -> {
            try {
                Stage stage = new Stage();
                Scene scene = new Scene(
                        FXMLLoader.load(getClass().getResource("/view/orderform.fxml"))
                );
                stage.setResizable(false);
                stage.setTitle("Order");
                stage.setScene(scene);
                stage.show();

            } catch (IOException e) {
                e.printStackTrace();
            }

        });

    }
}
