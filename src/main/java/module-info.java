module com.example.minakova_lr {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;

    opens com.example.minakova_lr to javafx.fxml;
    exports com.example.minakova_lr;
    exports com.example.minakova_lr.module;
    opens com.example.minakova_lr.module to javafx.fxml;
}