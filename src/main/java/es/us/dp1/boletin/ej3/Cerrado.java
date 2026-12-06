package es.us.dp1.boletin.ej3;

import org.jpatterns.gof.StatePattern;

/** Estado final: hereda todas las prohibiciones. */
@StatePattern.ConcreteState
public class Cerrado extends EstadoTicket {

    @Override
    public String nombre() { return "CERRADO"; }
}
