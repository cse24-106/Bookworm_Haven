module com.felix.bookwormlib {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires java.desktop;

    opens com.felix.bookwormlib to javafx.fxml;
    exports com.felix.bookwormlib;
    exports com.felix.bookwormlib.controllers;
    opens com.felix.bookwormlib.controllers to javafx.fxml;
    exports com.felix.bookwormlib.models;
    opens com.felix.bookwormlib.models to javafx.fxml;
    exports com.felix.bookwormlib.services;
    opens com.felix.bookwormlib.services to javafx.fxml;
}