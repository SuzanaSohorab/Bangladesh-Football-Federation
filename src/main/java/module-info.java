module com.example.bff_management {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires java.desktop;

    opens com.example.bff_management to javafx.fxml;
    opens com.example.bff_management.suzana_java.suzana_controller to javafx.fxml;
    opens com.example.bff_management.suzana_java.suzana_model_class to javafx.base;

    exports com.example.bff_management;
}