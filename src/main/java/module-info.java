module com.studentapp {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.studentapp to javafx.fxml;
    exports com.studentapp;
}