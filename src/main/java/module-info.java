module org.atividade3p2 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;       
    requires org.postgresql.jdbc; 

    opens org.atividade3p2.ui to javafx.fxml;
    opens org.atividade3p2.model to javafx.base;

    opens org.atividade3p2.dao to javafx.base;

    exports org.atividade3p2.ui;
    exports org.atividade3p2.model;
    exports org.atividade3p2.dao;
}
