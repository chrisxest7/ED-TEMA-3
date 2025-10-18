module com.crissystems.listofcomplexobjects {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.crissystems.listofcomplexobjects to javafx.fxml;
    exports com.crissystems.listofcomplexobjects;
    exports com.crissystems.listofcomplexobjects.controller;
    opens com.crissystems.listofcomplexobjects.controller to javafx.fxml;
}