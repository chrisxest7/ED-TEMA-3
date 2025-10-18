module com.crissystems.randomcolorchangebutton {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.crissystems.randomcolorchangebutton to javafx.fxml;
    exports com.crissystems.randomcolorchangebutton;
    exports com.crissystems.randomcolorchangebutton.controller;
    opens com.crissystems.randomcolorchangebutton.controller to javafx.fxml;
}