package ec.edu.espoch.calculadorainterface.controller.model;
import ec.edu.espoch.calculadorainterface.controller.interfaces.ControllerInterfaces;
import ec.edu.espoch.calculadorainterface.model.access.InterCalculadora;
import ec.edu.espoch.calculadorainterface.model.object.Calculadora;
import ec.edu.espoch.calculadoras.model.data.Calculadoras;

public class ControllerModel {

    private Calculadora calculadora;
    private ControllerInterfaces controllerInterface;
    private InterCalculadora metodosCalcu = new Calculadoras();

    public ControllerModel(ControllerInterfaces controllerInterface) {
        calculadora = new Calculadora();
        this.controllerInterface = controllerInterface;
    }

    public void controlador() {
        try {

            double Numero1 = Double.parseDouble(controllerInterface.getNumero1());
            double Numero2 = Double.parseDouble(controllerInterface.getNumero2());

            calculadora.setNum1(Numero1);
            calculadora.setNum2(Numero2);

            double resultados = metodosCalcu.sumar(calculadora);

            controllerInterface.mostrarerror();

        } catch (Exception e) {
            controllerInterface.mostrarerror();
        }
    }
}