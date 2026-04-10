module com.example.PingPongProject {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires org.junit.jupiter.api;
    requires org.junit.jupiter.engine;

    opens com.example.PingPongProject to javafx.fxml;
    exports com.example.PingPongProject;
    exports com.example.PingPongProject.Model;
    opens com.example.PingPongProject.Model to javafx.fxml;
}