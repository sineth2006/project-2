module lk.ijse.project_ii {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;
    requires java.sql;

    opens lk.ijse.project_ii.viewController to javafx.fxml;
    opens lk.ijse.project_ii.entity to javafx.base;
    exports lk.ijse.project_ii.viewController;
}
