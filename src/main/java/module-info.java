module com.example.lab2oop {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.example.lab2oop to javafx.fxml;
    exports com.example.lab2oop;
}