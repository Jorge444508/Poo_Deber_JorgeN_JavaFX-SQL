module ec.edu.esfot.institutojavafx {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens ec.edu.esfot.institutojavafx to javafx.fxml;
    opens ec.edu.esfot.institutojavafx.controladores to javafx.fxml;
    exports ec.edu.esfot.institutojavafx;
}