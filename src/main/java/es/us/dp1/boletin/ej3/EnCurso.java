package es.us.dp1.boletin.ej3;

import org.jpatterns.gof.StatePattern;

@StatePattern.ConcreteState
public class EnCurso extends EstadoTicket {

    @Override
    public void asignar(Ticket ticket, String tecnico) { // reasignación: no cambia de estado
        ticket.setTecnico(tecnico);
    }

    @Override
    public void resolver(Ticket ticket, String solucion) {
        if (solucion == null || solucion.isBlank())
            throw new IllegalArgumentException("Hay que describir la solución");
        ticket.setSolucion(solucion);
        ticket.cambiarEstado(new Resuelto());
    }

    @Override
    public String nombre() { return "EN_CURSO"; }
}
