module com.crissystems.simplequeuemanagement {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.crissystems.simplequeuemanagement to javafx.fxml;
    exports com.crissystems.simplequeuemanagement;
    exports com.crissystems.simplequeuemanagement.controller;
    opens com.crissystems.simplequeuemanagement.controller to javafx.fxml;
}