package es.us.dp1.boletin.ej3;

import org.jpatterns.gof.StatePattern;

@StatePattern.ConcreteState
public class Abierto extends EstadoTicket {

    @Override
    public void asignar(Ticket ticket, String tecnico) {
        ticket.setTecnico(tecnico);
        ticket.cambiarEstado(new EnCurso());
    }

    @Override
    public void cerrar(Ticket ticket) { // se descarta sin resolver
        ticket.cambiarEstado(new Cerrado());
    }

    @Override
    public String nombre() { return "ABIERTO"; }
}
