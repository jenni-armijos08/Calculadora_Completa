package ec.edu.espoch.calculadoras.model.data;

import ec.edu.espoch.calculadorainterface.model.access.InterCalculadora;
import ec.edu.espoch.calculadorainterface.model.object.Calculadora;



public class Calculadoras implements InterCalculadora {

    public double sumar(Calculadora calculadora) {
        return calculadora.getNum1() + calculadora.getNum2();
    }
}