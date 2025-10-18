module com.crissystems.stackmodel {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.crissystems.stackmodel to javafx.fxml;
    exports com.crissystems.stackmodel;
    exports com.crissystems.stackmodel.controller;
    opens com.crissystems.stackmodel.controller to javafx.fxml;
}