module com.example.cg_lab_7 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.cg_lab_7 to javafx.fxml;
    exports com.example.cg_lab_7;
}