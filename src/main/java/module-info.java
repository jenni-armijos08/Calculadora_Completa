module ec.edu.espoch.calculadorainterface {

    requires javafx.controls;
    requires javafx.fxml;

    exports ec.edu.espoch.calculadorainterface;

    opens ec.edu.espoch.calculadorainterface to javafx.fxml;

    opens ec.edu.espoch.calculadorainterface.controller.interfaces
            to javafx.fxml;
}