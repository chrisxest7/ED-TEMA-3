module com.crissystems.customerqueuesystem {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.crissystems.customerqueuesystem to javafx.fxml;
    exports com.crissystems.customerqueuesystem;
    exports com.crissystems.customerqueuesystem.controller;
    opens com.crissystems.customerqueuesystem.controller to javafx.fxml;
}