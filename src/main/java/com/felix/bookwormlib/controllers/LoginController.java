package com.felix.bookwormlib.controllers;

import com.felix.bookwormlib.models.DatabaseHandler;
import com.felix.bookwormlib.models.User;
import com.felix.bookwormlib.services.AuthService;
import com.felix.bookwormlib.services.AuthenticationException;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import java.io.IOException;

public class LoginController {
    @FXML
    private TextField txtUsername;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private Button loginButton;

    @FXML
    private Text errorMessage;

    private final DatabaseHandler dbHandler = new DatabaseHandler();
    private final AuthService authService = new AuthService(dbHandler);

    @FXML
    private void initialize() {
        //Sets initial focus
        txtUsername.requestFocus();
        errorMessage.setVisible(false);
    }

    //This is for the login button
    @FXML
    private void handleLogin(ActionEvent event) throws IOException {
        String username = txtUsername.getText();
        String password = txtPassword.getText();

        if(!validateInput(username, password)) {
            return;
        }

        try{
            User user = authService.authenticate(username, password);
            System.out.println("Login successful for: " + user.getEmail());
            loadDashboard(user);
        } catch (AuthenticationException e) {
            System.err.println("Login failed: " + e.getMessage());
            showError(e.getMessage());
        }
    }

    //Validates the input
    private boolean validateInput(String username, String password) {
        if(username.isEmpty() || password.isEmpty()) {
            showError("Please fill in all fields");
            return false;
        }
        return true;
    }

    //Shows the error message
    private void showError(String message) {
        errorMessage.setText(message);
        errorMessage.setVisible(true);
    }

    //Loads the next dashboard
    private void loadDashboard (User user) {
        try{
            System.out.println("Loading dashboard for: " + (user.isAdmin() ? "Admin" : "Customer"));
            String fxmlPath = user.isAdmin() ?
                    "/com/felix/bookwormlib/views/admin-dashboard.fxml" :
                    "/com/felix/bookwormlib/views/customer-dashboard.fxml";

            System.out.println("Loading FXML from: " + fxmlPath);
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));

            if (loader.getLocation() == null) {
                throw new IOException("FXML file not found: " + fxmlPath);
            }

            Parent root = loader.load();
            System.out.println("FXML loaded successfully ");

            //This sends user data to the dashboard controller
            if (user.isAdmin()) {
                loader.<AdminDashboardController>getController().setUser(user);
            } else {
                loader.<CustomerDashboardController>getController().setUser(user);
            }

            //When switching scenes
            Stage stage = (Stage) loginButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.centerOnScreen();
        } catch (IOException e) {
            System.out.println("Dashboard loading error: " + e.getMessage());
            showError("Error loading dashboard" + e.getMessage());
            e.printStackTrace();
        }
    }

    //When the Enter key is pressed in the password field it logs in
    @FXML
    private void handlePasswordEnter(ActionEvent event) {
        try {
            handleLogin(event);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}