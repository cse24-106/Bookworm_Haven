package com.felix.bookwormlib.controllers;

import com.felix.bookwormlib.models.DatabaseHandler;
import com.felix.bookwormlib.models.User;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import com.felix.bookwormlib.models.Book;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;

public class AdminDashboardController {
    @FXML private Label Admin_names;
    @FXML private Label nav_Adminusername;
    @FXML private Label nav_AdminID;
    @FXML private Label Date;
    @FXML private AnchorPane AdminDashboardform;
    @FXML private AnchorPane SearchForABookform;
    @FXML private AnchorPane AddNewBookform;
    @FXML private AnchorPane BookSalesform;
    @FXML private AnchorPane SearchandEditusersform;
    @FXML private AnchorPane AdminProfileform;
    @FXML private Label AdminProfileform_adminID;
    @FXML private TextField AdminProfileform_name_txtarea;
    @FXML private TextField AdminProfileform_address_txtarea;
    @FXML private Label AdminDashboardform_Adminprofile_AdminID;
    @FXML private Label AdminDashboardform_Adminprofile_Name;
    @FXML private Label AdminDashboardform_Adminprofile_Username;
    @FXML private Label AdminDashboardform_Adminprofile_address;
    @FXML private TextField AdminProfileform_password_txtarea;
    @FXML private TextField AddNewBookform_title_txtarea;
    @FXML private TextField AddNewBookform_genrre_txtarea;
    @FXML private TextField AddNewBookform_isbn_txtarea;
    @FXML private TextField AddNewBookform_author_txtarea;
    @FXML private TextField AddNewBookform_price_txtarea;
    @FXML private Button AddNewBookform_reset_btn;
    @FXML private Button AddNewBookform_submit_btn;

    @FXML private TableView<Book> AdminDashboardform_books_table;
    @FXML private TableColumn<Book, String> col_title;
    @FXML private TableColumn<Book, String> col_isbn;
    @FXML private TableColumn<Book, String> col_author;
    @FXML private TableColumn<Book, String> col_genre;
    @FXML private TableColumn<Book, Double> col_price;
    @FXML private TableColumn<Book, Boolean> col_available;

    @FXML private TableView<Book> SearchForABookform_Searchedbooks;
    @FXML private TableColumn<Book, String> SearchForABookform_table_title;
    @FXML private TableColumn<Book, String> SearchForABookform_table_ISBN;
    @FXML private TableColumn<Book, String> SearchForABookform_table_author;
    @FXML private TableColumn<Book, String> SearchForABookform_table_genre;
    @FXML private TableColumn<Book, Double> SearchForABookform_table_price;
    @FXML private TableColumn<Book, Boolean> SearchForABookform_table_available;

    @FXML private TableView<Book> AddNewBookform_table;
    @FXML private TableColumn<Book, String> AddNewBookform_table_title;
    @FXML private TableColumn<Book, String> AddNewBookform_table_isbn;
    @FXML private TableColumn<Book, String> AddNewBookform_table_author;
    @FXML private TableColumn<Book, String> AddNewBookform_table_genre;
    @FXML private TableColumn<Book, Double> AddNewBookform_table_price;
    @FXML private TableColumn<Book, Boolean> AddNewBookform_table_available;

    @FXML private TableView<Book> Booksales;
    @FXML private TableColumn<Book, String> booksalesform_table_title;
    @FXML private TableColumn<Book, String> booksalesform_table_isbn;
    @FXML private TableColumn<Book, String> booksalesform_table_author;
    @FXML private TableColumn<Book, String> booksalesform_table_genre;
    @FXML private TableColumn<Book, Double> booksalesform_table_price;
    @FXML private TableColumn<Book, Boolean> booksalesform_table_available;

    @FXML private TableView<User> AdminDashboardform_customerdetails_table;
    @FXML private TableColumn<User, Integer> Customerdetails_table_ID;
    @FXML private TableColumn<User, String> Customerdetails_table_Names;
    @FXML private TableColumn<User, String> Customerdetails_table_Email;
    @FXML private TableColumn<User, String> Customerdetails_table_Address;
    @FXML private TableColumn<User, String> Customerdetails_table_Password;
    @FXML private TableColumn<User, Boolean> Customerdetails_table_Admin;

    @FXML private TableView<User> SearchandEditusersform_table;
    @FXML private TableColumn<User, Integer> SearchandEditusersform_table_ID;
    @FXML private TableColumn<User, String> SearchandEditusersform_table_names;
    @FXML private TableColumn<User, String> SearchandEditusersform_table_email;
    @FXML private TableColumn<User, String> SearchandEditusersform_table_address;
    @FXML private TableColumn<User, String> SearchandEditusersform_table_password;
    @FXML private TableColumn<User, Boolean> SearchandEditusersform_table_Admin;
    @FXML private TextField SearchandEditusersform_name;
    @FXML private TextField SearchandEditusersform_email;
    @FXML private TextField SearchandEditusersform_address;
    @FXML private TextField SearchandEditusersform_password;
    @FXML private CheckBox SearchandEditusersform_isAdmin;

    @FXML private Button SearchandEditusersform_reset_btn;
    @FXML private Button SearchandEditusersform_addnewuser_btn;

    private final DatabaseHandler dbHandler = new DatabaseHandler();
    private User currentUser;

    @FXML
    public void initialize() {
        setupBookTable();
        setupUserTable();
    }

    public void setUser(User user){
        this.currentUser = user;
        initializeWithUser();
    }

    private void initializeWithUser(){
        System.out.println("Admin logged in: " + currentUser.getName());

        if (currentUser != null) {
            // Set admin information
            Admin_names.setText(currentUser.getName());
            nav_Adminusername.setText(currentUser.getEmail());
            nav_AdminID.setText(String.valueOf(currentUser.getId()));

            Date.setText(LocalDate.now().format(DateTimeFormatter.ofPattern("MMMM dd, yyyy")));

            AdminDashboardform_Adminprofile_AdminID.setText(String.valueOf(currentUser.getId()));
            AdminDashboardform_Adminprofile_Name.setText(currentUser.getName());
            AdminDashboardform_Adminprofile_Username.setText(currentUser.getAddress());
            AdminDashboardform_Adminprofile_address.setText(currentUser.getPassword());
            AdminProfileform_adminID.setText(String.valueOf(currentUser.getId()));
            AdminProfileform_name_txtarea.setText(currentUser.getName());
            AdminProfileform_address_txtarea.setText(currentUser.getAddress());
            AdminProfileform_password_txtarea.setText(currentUser.getPassword());

            setupUserTable();
            setupBookTable();
            loadBooksToTable();
            loadUsersToTable();
            setupAddBookForm();
            setupAddUserForm();
            setupAddUserFormreset();
            setupAddBookFormreset();

            setActiveForm(AdminDashboardform);
        }
    }

    private void setupUserTable() {
        // Set up customer details table
        Customerdetails_table_ID.setCellValueFactory(new PropertyValueFactory<>("id"));
        Customerdetails_table_Names.setCellValueFactory(new PropertyValueFactory<>("name"));
        Customerdetails_table_Email.setCellValueFactory(new PropertyValueFactory<>("email"));
        Customerdetails_table_Address.setCellValueFactory(new PropertyValueFactory<>("address"));
        Customerdetails_table_Password.setCellValueFactory(new PropertyValueFactory<>("password"));
        Customerdetails_table_Admin.setCellValueFactory(new PropertyValueFactory<>("admin"));

        Customerdetails_table_Admin.setCellFactory(tc -> new TableCell<User, Boolean>() {
            @Override
            protected void updateItem(Boolean isAdmin, boolean empty) {
                super.updateItem(isAdmin, empty);
                setText(empty ? "" : isAdmin ? "Yes" : "No");
            }
        });

        SearchandEditusersform_table_ID.setCellValueFactory(new PropertyValueFactory<>("id"));
        SearchandEditusersform_table_names.setCellValueFactory(new PropertyValueFactory<>("name"));
        SearchandEditusersform_table_email.setCellValueFactory(new PropertyValueFactory<>("email"));
        SearchandEditusersform_table_address.setCellValueFactory(new PropertyValueFactory<>("address"));
        SearchandEditusersform_table_password.setCellValueFactory(new PropertyValueFactory<>("password"));
        SearchandEditusersform_table_Admin.setCellValueFactory(new PropertyValueFactory<>("admin"));

        SearchandEditusersform_table_Admin.setCellFactory(tc -> new TableCell<User, Boolean>() {
            @Override
            protected void updateItem(Boolean isAdmin, boolean empty) {
                super.updateItem(isAdmin, empty);
                setText(empty ? "" : isAdmin ? "Yes" : "No");
            }
        });
    }

        private void setActiveForm(AnchorPane activeForm) {
        AdminDashboardform.setVisible(false);
        SearchForABookform.setVisible(false);
        AddNewBookform.setVisible(false);
        BookSalesform.setVisible(false);
        SearchandEditusersform.setVisible(false);
        AdminProfileform.setVisible(false);

        activeForm.setVisible(true);
    }

    private void setupBookTable() {
        //Admin dashboard form
        col_title.setCellValueFactory(new PropertyValueFactory<>("title"));
        col_isbn.setCellValueFactory(new PropertyValueFactory<>("isbn"));
        col_author.setCellValueFactory(new PropertyValueFactory<>("author"));
        col_genre.setCellValueFactory(new PropertyValueFactory<>("genre"));
        col_price.setCellValueFactory(new PropertyValueFactory<>("price"));
        col_available.setCellValueFactory(new PropertyValueFactory<>("available"));

        col_available.setCellFactory(tc -> new TableCell<Book, Boolean>() {
            @Override
            protected void updateItem(Boolean available, boolean empty) {
                super.updateItem(available, empty);
                setText(empty ? "" : available ? "Yes" : "No");
            }
        });

        col_price.setCellFactory(tc -> new TableCell<Book, Double>() {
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

        //Search for a book form
        SearchForABookform_table_title.setCellValueFactory(new PropertyValueFactory<>("title"));
        SearchForABookform_table_ISBN.setCellValueFactory(new PropertyValueFactory<>("isbn"));
        SearchForABookform_table_author.setCellValueFactory(new PropertyValueFactory<>("author"));
        SearchForABookform_table_genre.setCellValueFactory(new PropertyValueFactory<>("genre"));
        SearchForABookform_table_price.setCellValueFactory(new PropertyValueFactory<>("price"));
        SearchForABookform_table_available.setCellValueFactory(new PropertyValueFactory<>("available"));

        SearchForABookform_table_available.setCellFactory(tc -> new TableCell<Book, Boolean>() {
            @Override
            protected void updateItem(Boolean available, boolean empty) {
                super.updateItem(available, empty);
                setText(empty ? "" : available ? "Yes" : "No");
            }
        });

        SearchForABookform_table_price.setCellFactory(tc -> new TableCell<Book, Double>() {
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

        //Add new book dashboard form
        AddNewBookform_table_title.setCellValueFactory(new PropertyValueFactory<>("title"));
        AddNewBookform_table_isbn.setCellValueFactory(new PropertyValueFactory<>("isbn"));
        AddNewBookform_table_author.setCellValueFactory(new PropertyValueFactory<>("author"));
        AddNewBookform_table_genre.setCellValueFactory(new PropertyValueFactory<>("genre"));
        AddNewBookform_table_price.setCellValueFactory(new PropertyValueFactory<>("price"));
        AddNewBookform_table_available.setCellValueFactory(new PropertyValueFactory<>("available"));

        AddNewBookform_table_available.setCellFactory(tc -> new TableCell<Book, Boolean>() {
            @Override
            protected void updateItem(Boolean available, boolean empty) {
                super.updateItem(available, empty);
                setText(empty ? "" : available ? "Yes" : "No");
            }
        });

        AddNewBookform_table_price.setCellFactory(tc -> new TableCell<Book, Double>() {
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

        //Book sales dashboard form
        booksalesform_table_title.setCellValueFactory(new PropertyValueFactory<>("title"));
        booksalesform_table_isbn.setCellValueFactory(new PropertyValueFactory<>("isbn"));
        booksalesform_table_author.setCellValueFactory(new PropertyValueFactory<>("author"));
        booksalesform_table_genre.setCellValueFactory(new PropertyValueFactory<>("genre"));
        booksalesform_table_price.setCellValueFactory(new PropertyValueFactory<>("price"));
        booksalesform_table_available.setCellValueFactory(new PropertyValueFactory<>("available"));

        booksalesform_table_available.setCellFactory(tc -> new TableCell<Book, Boolean>() {
            @Override
            protected void updateItem(Boolean available, boolean empty) {
                super.updateItem(available, empty);
                setText(empty ? "" : available ? "Yes" : "No");
            }
        });

        booksalesform_table_price.setCellFactory(tc -> new TableCell<Book, Double>() {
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
        AdminDashboardform_books_table.getItems().setAll(books);
        SearchForABookform_Searchedbooks.getItems().setAll(books);
        AddNewBookform_table.getItems().setAll(books);
        Booksales.getItems().setAll(books);
    }

    private void loadUsersToTable() {
        try {
            List<User> users = dbHandler.getAllUsers();
            AdminDashboardform_customerdetails_table.getItems().setAll(users);
            SearchandEditusersform_table.getItems().setAll(users);
            System.out.println("Loaded " + users.size() + " users to table");
        } catch (IOException e) {
            System.err.println("Error loading users: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    private void setupAddBookForm() {
        AddNewBookform_submit_btn.setOnAction(this::handleAddNewBook);
    }

    @FXML
    private void handleAddNewBook(ActionEvent event) {
        // Get input values
        String isbn = AddNewBookform_isbn_txtarea.getText().trim();
        String title = AddNewBookform_title_txtarea.getText().trim();
        String author = AddNewBookform_author_txtarea.getText().trim();
        String genre = AddNewBookform_genrre_txtarea.getText().trim();
        String priceText = AddNewBookform_price_txtarea.getText().trim();

        // Validate input
        if (isbn.isEmpty() || title.isEmpty() || author.isEmpty() || genre.isEmpty() || priceText.isEmpty()) {
            showAlert("Input Error", "All fields are required!");
            return;
        }

        try {
            double price = Double.parseDouble(priceText);
            if (price <= 0) throw new NumberFormatException();

            // Create and save book
            Book newBook = new Book(isbn, title, author, genre, price, true);
            dbHandler.saveBook(newBook);

            // Update UI
            loadBooksToTable();
            clearAddBookForm();
            showAlert("Success", "Book added successfully!");

        } catch (NumberFormatException e) {
            showAlert("Input Error", "Please enter a valid price (positive number)");
        }
    }

    private void clearAddBookForm() {
        AddNewBookform_isbn_txtarea.clear();
        AddNewBookform_title_txtarea.clear();
        AddNewBookform_author_txtarea.clear();
        AddNewBookform_genrre_txtarea.clear();
        AddNewBookform_price_txtarea.clear();
    }

    private void setupAddBookFormreset() {
        AddNewBookform_reset_btn.setOnAction(this::clearAddBookForm);
    }

    //Add new user
    private void setupAddUserForm() {
        SearchandEditusersform_addnewuser_btn.setOnAction(this::handleAddNewUser);
    }

    @FXML
    private void handleAddNewUser(ActionEvent event) {
        // Get input values
        String names = SearchandEditusersform_name.getText().trim();
        String email = SearchandEditusersform_email.getText().trim();
        String address = SearchandEditusersform_address.getText().trim();
        String password = SearchandEditusersform_password.getText().trim();
        boolean isAdmin = SearchandEditusersform_isAdmin.isSelected();

        // Validate input
        if (names.isEmpty() || email.isEmpty() || address.isEmpty() || password.isEmpty()) {
            showAlert("Input Error", "All fields are required!");
            return;
        }

        try {
            // Create and save user
            int newId = dbHandler.generateUserId();
            User newUser= new User(newId, names, email, address, password, isAdmin);

            dbHandler.saveUser(newUser);

            // Update UI
            loadUsersToTable();
            clearAddUserForm();
            showAlert("Success", "User added successfully!");

        } catch (NumberFormatException e) {
            showAlert("Database Error", "Failed to add new user");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void clearAddUserForm() {
        SearchandEditusersform_name.clear();
        SearchandEditusersform_email.clear();
        SearchandEditusersform_address.clear();
        SearchandEditusersform_password.clear();
        SearchandEditusersform_isAdmin.setSelected(false);
    }

    private void setupAddUserFormreset() {
        SearchandEditusersform_reset_btn.setOnAction(this::clearAddUserForm);
    }

    @FXML
    private void clearAddUserForm(ActionEvent event) {
        SearchandEditusersform_name.clear();
        SearchandEditusersform_email.clear();
        SearchandEditusersform_address.clear();
        SearchandEditusersform_password.clear();
        SearchandEditusersform_isAdmin.setSelected(false);
    }

    @FXML
    private void clearAddBookForm(ActionEvent actionEvent) {
        AddNewBookform_isbn_txtarea.clear();
        AddNewBookform_title_txtarea.clear();
        AddNewBookform_author_txtarea.clear();
        AddNewBookform_genrre_txtarea.clear();
        AddNewBookform_price_txtarea.clear();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML
    private void showDashboard(ActionEvent event) {
        loadBooksToTable();
        loadUsersToTable();
        setActiveForm(AdminDashboardform);
    }

    @FXML
    private void showSearchBook(ActionEvent event) {
        setActiveForm(SearchForABookform);
    }

    @FXML
    private void showAddbook(ActionEvent event) {
        setActiveForm(AddNewBookform);
    }

    @FXML
    private void showBooksales(ActionEvent event) {
        setActiveForm(BookSalesform);
    }

    @FXML
    private void handleRefreshUsers(ActionEvent event) {
        loadUsersToTable();
    }

    @FXML
    private void showEdituser(ActionEvent event) {
        setActiveForm(SearchandEditusersform);
    }

    @FXML
    private void showViewprofile(ActionEvent event) {
        setActiveForm(AdminProfileform);
    }

    @FXML
    private void exitApplication(ActionEvent event) {
        System.exit(0);
    }
}