module org.atividade3p2 {
    requires javafx.controls;
    requires javafx.fxml;

    opens org.atividade3p2.ui to javafx.fxml;
    exports org.atividade3p2.ui;

    exports org.atividade3p2.model;
    exports org.atividade3p2.dao;
}
