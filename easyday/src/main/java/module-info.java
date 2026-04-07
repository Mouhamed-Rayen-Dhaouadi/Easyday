module com.example.easyday {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.easyday to javafx.fxml;
    exports com.example.easyday;
    exports controller;
    opens controller to javafx.fxml;
}