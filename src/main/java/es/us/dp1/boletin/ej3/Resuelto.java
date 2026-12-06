package es.us.dp1.boletin.ej3;

import org.jpatterns.gof.StatePattern;

@StatePattern.ConcreteState
public class Resuelto extends EstadoTicket {

    public static final int MAX_REAPERTURAS = 2;

    @Override
    public void cerrar(Ticket ticket) {
        ticket.cambiarEstado(new Cerrado());
    }

    @Override
    public void reabrir(Ticket ticket) {
        if (ticket.getReaperturas() >= MAX_REAPERTURAS)
            throw new IllegalStateException("Demasiadas reaperturas: hay que escalar el ticket");
        ticket.setReaperturas(ticket.getReaperturas() + 1);
        ticket.setSolucion(null);
        ticket.cambiarEstado(new EnCurso()); // mismo técnico
    }

    @Override
    public String nombre() { return "RESUELTO"; }
}
