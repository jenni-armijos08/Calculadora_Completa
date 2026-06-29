/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package ec.edu.espoch.calculadorainterface.controller.interfaces;



import java.text.DecimalFormat;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class ControllerInterfaces {

    @FXML
    private TextField txtNumero1;

    @FXML
    private TextField txtNumero2;

    @FXML
    private Label lblResultado;

    @FXML
    private Label lblMensaje;

    private final DecimalFormat formato = new DecimalFormat("#.########");

    @FXML
    private void sumar() {
        calcular("+");
    }

    @FXML
    private void restar() {
        calcular("-");
    }

    @FXML
    private void multiplicar() {
        calcular("*");
    }

    @FXML
    private void dividir() {
        calcular("/");
    }

    private void calcular(String operacion) {

        limpiarErrores();

        if (txtNumero1.getText().isBlank()) {
            mostrarError("Ingrese el primer número.", txtNumero1);
            return;
        }

        if (txtNumero2.getText().isBlank()) {
            mostrarError("Ingrese el segundo número.", txtNumero2);
            return;
        }

        try {

            double numero1 = convertirNumero(txtNumero1.getText());
            double numero2 = convertirNumero(txtNumero2.getText());

            double resultado;
            String nombreOperacion;

            switch (operacion) {

                case "+":
                    resultado = numero1 + numero2;
                    nombreOperacion = "SUMA";
                    break;

                case "-":
                    resultado = numero1 - numero2;
                    nombreOperacion = "RESTA";
                    break;

                case "*":
                    resultado = numero1 * numero2;
                    nombreOperacion = "MULTIPLICACIÓN";
                    break;

                case "/":

                    if (numero2 == 0) {
                        mostrarError(
                                "No se puede dividir para cero.",
                                txtNumero2
                        );
                        return;
                    }

                    resultado = numero1 / numero2;
                    nombreOperacion = "DIVISIÓN";
                    break;

                default:
                    lblMensaje.setText("Operación no válida.");
                    return;
            }

            lblResultado.setText(
                    formato.format(numero1)
                    + " " + operacion + " "
                    + formato.format(numero2)
                    + " = "
                    + formato.format(resultado)
            );

            lblMensaje.setText(
                    "✓ " + nombreOperacion + " realizada correctamente"
            );

        } catch (NumberFormatException e) {

            lblResultado.setText("Resultado: 0");
            lblMensaje.setText(
                    "⚠ Error: ingrese únicamente números válidos."
            );
        }
    }

    private double convertirNumero(String texto) {

        String numeroCorregido = texto
                .trim()
                .replace(",", ".");

        return Double.parseDouble(numeroCorregido);
    }

    private void mostrarError(String mensaje, TextField campo) {

        lblResultado.setText("Resultado: 0");
        lblMensaje.setText(mensaje);

        if (!campo.getStyleClass().contains("campo-error")) {
            campo.getStyleClass().add("campo-error");
        }

        campo.requestFocus();
    }

    private void limpiarErrores() {

        lblMensaje.setText("");

        txtNumero1.getStyleClass().remove("campo-error");
        txtNumero2.getStyleClass().remove("campo-error");
    }

    @FXML
    private void limpiar() {

        txtNumero1.clear();
        txtNumero2.clear();

        lblResultado.setText("Resultado: 0");
        lblMensaje.setText("Calculadora lista para una nueva operación.");

        txtNumero1.getStyleClass().remove("campo-error");
        txtNumero2.getStyleClass().remove("campo-error");

        txtNumero1.requestFocus();
    }

    public String getNumero1() {
        return txtNumero1.getText();
    }

    public String getNumero2() {
        return txtNumero2.getText();
    }

    public void mostrar(double resultado) {
        lblResultado.setText("Resultado: " + formato.format(resultado));
    }

    public void mostrarerror() {
        lblMensaje.setText("⚠ Error al realizar la operación.");
    }
}