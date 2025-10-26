module com.anoman.mechinerepair {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;
    requires mysql.connector.j;       // MySQL driver
    requires org.apache.poi.ooxml;    // Apache POI (Excel)
    requires com.github.librepdf.openpdf; // OpenPDF
    requires org.slf4j;
    requires java.sql;
    requires static lombok;
    requires commons.math3;
    requires java.desktop;

    // parent
    opens com.anoman.mechinerepair to javafx.fxml;
    exports com.anoman.mechinerepair;
    opens com.anoman.mechinerepair.util to javafx.fxml;

    //commons
    opens com.anoman.mechinerepair.commons to javafx.fxml;
    exports com.anoman.mechinerepair.commons;

    //config
    opens com.anoman.mechinerepair.config to javafx.fxml;
    exports com.anoman.mechinerepair.config;

    //controller
    opens com.anoman.mechinerepair.controller to javafx.fxml;
    exports com.anoman.mechinerepair.controller;

    //model
    opens com.anoman.mechinerepair.model.user to javafx.fxml;
    exports com.anoman.mechinerepair.model.user;

    //repository
    opens com.anoman.mechinerepair.repository.user to javafx.fxml;
    exports com.anoman.mechinerepair.repository.user;

    //security
    opens com.anoman.mechinerepair.security to javafx.fxml;
    exports com.anoman.mechinerepair.security;

    //service
    opens com.anoman.mechinerepair.service.user to javafx.fxml;
    exports com.anoman.mechinerepair.service.user;

    //shared

    //utility
    opens com.anoman.mechinerepair.utility to javafx.fxml;
    exports com.anoman.mechinerepair.utility;
    opens com.anoman.mechinerepair.utility.alert to javafx.fxml;
    exports com.anoman.mechinerepair.utility.alert;
    exports com.anoman.mechinerepair.shared;
    opens com.anoman.mechinerepair.shared to javafx.fxml;

}