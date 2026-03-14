package com.felix.bookwormlib.controllers;

import com.felix.bookwormlib.models.DatabaseHandler;
import com.felix.bookwormlib.models.User;
import com.felix.bookwormlib.models.Book;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

public class CustomerDashboardController {
    @FXML private Label titleCustomerName;
    @FXML private Label nav_Username;
    @FXML private Label nav_CustomerID;
    @FXML private Label Date;
    @FXML private AnchorPane CustomerDashboardform;
    @FXML private AnchorPane SearchForABookform;
    @FXML private AnchorPane PurchaseABookform;
    @FXML private AnchorPane Profileform;
    @FXML private Button nav_Dashboard_btn;
    @FXML private Button Search_for_book_btn;
    @FXML private Button Purchase_book_btn;
    @FXML private Button Customer_Profile_btn;
    @FXML private Button ExitApplication;
    @FXML private Label Profileform_CustomerID;
    @FXML private TextField Profileform_Customername;
    @FXML private TextField Profileform_Customeraddress;
    @FXML private TextField Profileform_Customerpassword;
    @FXML private TextField Searchfor_book_txtarea;
    @FXML private TextField PurchaseABookform_searchbox;
    @FXML private TextField PurchaseABookform_isbn_box1;
    @FXML private TextField PurchaseABookform_Quantity_box;

    @FXML private TableView<Book> dashboardBooksTable;
    @FXML private TableColumn<Book, String> colTitle_dash;
    @FXML private TableColumn<Book, String> colISBN_dash;
    @FXML private TableColumn<Book, String> colAuthor_dash;
    @FXML private TableColumn<Book, String> colGenre_dash;
    @FXML private TableColumn<Book, Double> colPrice_dash;
    @FXML private TableColumn<Book, Boolean> colAvailable_dash;

    @FXML private TableView<Book> searchBooksTable;
    @FXML private TableColumn<Book, String> colTitle_search;
    @FXML private TableColumn<Book, String> colISBN_search;
    @FXML private TableColumn<Book, String> colAuthor_search;
    @FXML private TableColumn<Book, String> colGenre_search;
    @FXML private TableColumn<Book, Double> colPrice_search;
    @FXML private TableColumn<Book, Boolean> colAvailable_search;

    @FXML private TableView<Book> purchaseBooksTable;
    @FXML private TableColumn<Book, String> colTitle_purchase;
    @FXML private TableColumn<Book, String> colISBN_purchase;
    @FXML private TableColumn<Book, String> colAuthor_purchase;
    @FXML private TableColumn<Book, String> colGenre_purchase;
    @FXML private TableColumn<Book, Double> colPrice_purchase;
    @FXML private TableColumn<Book, Boolean> colAvailable_purchase;

    private final DatabaseHandler dbHandler = new DatabaseHandler();
    private ObservableList<Book> allBooks = FXCollections.observableArrayList();
    private User currentUser;

    public void initialize() {
        setupBookTable();
    }

    public void setUser(User user){
        this.currentUser = user;
        initializeWithUser();
    }

    private void initializeWithUser() {
        System.out.println("Customer logged in: " + currentUser.getName());

        if (currentUser != null) {
            titleCustomerName.setText(currentUser.getName());
            nav_Username.setText(currentUser.getEmail());
            nav_CustomerID.setText(String.valueOf(currentUser.getId()));

            Date.setText(LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));

            Profileform_CustomerID.setText(String.valueOf(currentUser.getId()));
            Profileform_Customername.setText(currentUser.getName());
            Profileform_Customeraddress.setText(currentUser.getAddress());
            Profileform_Customerpassword.setText(currentUser.getPassword());

            setupBookTable();
            loadBooksToTable();
            setupSearchFunctionality();
            setActiveForm(CustomerDashboardform);
        }
    }

    private void setActiveForm(AnchorPane activeForm){
        // Hides all forms
        CustomerDashboardform.setVisible(false);
        SearchForABookform.setVisible(false);
        PurchaseABookform.setVisible(false);
        Profileform.setVisible(false);

        // Show the active form
        activeForm.setVisible(true);
    }

    // Configure columns for a table
    private void setupBookTable() {
        colTitle_dash.setCellValueFactory(new PropertyValueFactory<>("title"));
        colISBN_dash.setCellValueFactory(new PropertyValueFactory<>("isbn"));
        colAuthor_dash.setCellValueFactory(new PropertyValueFactory<>("author"));
        colGenre_dash.setCellValueFactory(new PropertyValueFactory<>("genre"));
        colPrice_dash.setCellValueFactory(new PropertyValueFactory<>("price"));
        colAvailable_dash.setCellValueFactory(new PropertyValueFactory<>("available"));

        colAvailable_dash.setCellFactory(tc -> new TableCell<Book, Boolean>() {
            @Override
            protected void updateItem(Boolean available, boolean empty) {
                super.updateItem(available, empty);
                setText(empty ? "" : available ? "Yes" : "No");
            }
        });

        colPrice_dash.setCellFactory(tc -> new TableCell<Book, Double>() {
            @Override
            protected void updateItem(Double price, boolean empty) {
                super.updateItem(price, empty);
                if (empty || price == null) {
                    setText("");
                } else {
                    setText(String.format("P%.2f", price));
                }
            }
        });

        colTitle_search.setCellValueFactory(new PropertyValueFactory<>("title"));
        colISBN_search.setCellValueFactory(new PropertyValueFactory<>("isbn"));
        colAuthor_search.setCellValueFactory(new PropertyValueFactory<>("author"));
        colGenre_search.setCellValueFactory(new PropertyValueFactory<>("genre"));
        colPrice_search.setCellValueFactory(new PropertyValueFactory<>("price"));
        colAvailable_search.setCellValueFactory(new PropertyValueFactory<>("available"));

        colAvailable_search.setCellFactory(tc -> new TableCell<Book, Boolean>() {
            @Override
            protected void updateItem(Boolean available, boolean empty) {
                super.updateItem(available, empty);
                setText(empty ? "" : available ? "Yes" : "No");
            }
        });

        colPrice_search.setCellFactory(tc -> new TableCell<Book, Double>() {
            @Override
            protected void updateItem(Double price, boolean empty) {
                super.updateItem(price, empty);
                if (empty || price == null) {
                    setText("");
                } else {
                    setText(String.format("P%.2f", price));
                }
            }
        });

        colTitle_purchase.setCellValueFactory(new PropertyValueFactory<>("title"));
        colISBN_purchase.setCellValueFactory(new PropertyValueFactory<>("isbn"));
        colAuthor_purchase.setCellValueFactory(new PropertyValueFactory<>("author"));
        colGenre_purchase.setCellValueFactory(new PropertyValueFactory<>("genre"));
        colPrice_purchase.setCellValueFactory(new PropertyValueFactory<>("price"));
        colAvailable_purchase.setCellValueFactory(new PropertyValueFactory<>("available"));

        colAvailable_purchase.setCellFactory(tc -> new TableCell<Book, Boolean>() {
            @Override
            protected void updateItem(Boolean available, boolean empty) {
                super.updateItem(available, empty);
                setText(empty ? "" : available ? "Yes" : "No");
            }
        });

        colPrice_purchase.setCellFactory(tc -> new TableCell<Book, Double>() {
            @Override
            protected void updateItem(Double price, boolean empty) {
                super.updateItem(price, empty);
                if (empty || price == null) {
                    setText("");
                } else {
                    setText(String.format("P%.2f", price));
                }
            }
        });
    }

    private void loadBooksToTable() {
        List<Book> books = dbHandler.loadBooks();
        allBooks.setAll(books); //Stores all books

        //Sets all books initially
        dashboardBooksTable.getItems().setAll(books);
        searchBooksTable.getItems().setAll(books);
        purchaseBooksTable.getItems().setAll(books);
    }

    private void setupSearchFunctionality() {
        // Add listener to search field
        Searchfor_book_txtarea.textProperty().addListener((observable, oldValue, newValue) -> {
            filterBooks(newValue);
        });

        // Add similar for purchase form if needed
        PurchaseABookform_searchbox.textProperty().addListener((observable, oldValue, newValue) -> {
            filterPurchaseBooks(newValue);
        });
    }

    // Filter books for search form
    private void filterBooks(String searchText) {
        if (searchText == null || searchText.isEmpty()) {
            searchBooksTable.setItems(allBooks);
            return;
        }

        String lowerCaseFilter = searchText.toLowerCase();
        ObservableList<Book> filteredBooks = allBooks.stream()
                .filter(book ->
                        book.getTitle().toLowerCase().contains(lowerCaseFilter) ||
                                book.getIsbn().toLowerCase().contains(lowerCaseFilter) ||
                                book.getAuthor().toLowerCase().contains(lowerCaseFilter))
                .collect(Collectors.toCollection(FXCollections::observableArrayList));

        searchBooksTable.setItems(filteredBooks);
    }

    private void filterPurchaseBooks(String searchText) {
        if (searchText == null || searchText.isEmpty()) {
            purchaseBooksTable.setItems(allBooks);
            return;
        }

        String lowerCaseFilter = searchText.toLowerCase();
        ObservableList<Book> filteredBooks = allBooks.stream()
                .filter(book ->
                        book.getTitle().toLowerCase().contains(lowerCaseFilter) ||
                                book.getIsbn().toLowerCase().contains(lowerCaseFilter) ||
                                book.getAuthor().toLowerCase().contains(lowerCaseFilter))
                .collect(Collectors.toCollection(FXCollections::observableArrayList));

        purchaseBooksTable.setItems(filteredBooks);
    }

    @FXML private void showDashboard(ActionEvent event) {
            setActiveForm(CustomerDashboardform);
    }

    @FXML private void showSearch(ActionEvent event) {
        setActiveForm(SearchForABookform);
    }

    @FXML private void showPurchase(ActionEvent event) {
        setActiveForm(PurchaseABookform);
    }

    @FXML private void showProfile(ActionEvent event) {
        setActiveForm(Profileform);
    }

    @FXML private void exitApplication(ActionEvent event) {
        System.exit(0);
    }

    @FXML
    private void saveProfile(ActionEvent event) {
        // Update user data
        currentUser.setName(Profileform_Customername.getText());
        currentUser.setAddress(Profileform_Customeraddress.getText());
        currentUser.setPassword(Profileform_Customerpassword.getText());

        System.out.println("Profile saved for: " + currentUser.getName());
    }
}