package es.us.dp1.boletin.ej3;

import org.jpatterns.gof.StatePattern;

/**
 * Por defecto toda operación está PROHIBIDA. Cada estado concreto
 * sobrescribe solo las que sí permite (así no repetimos 12 throws).
 */
@StatePattern.State
public abstract class EstadoTicket {

    public void asignar(Ticket ticket, String tecnico) { prohibido("asignar"); }
    public void resolver(Ticket ticket, String solucion) { prohibido("resolver"); }
    public void cerrar(Ticket ticket) { prohibido("cerrar"); }
    public void reabrir(Ticket ticket) { prohibido("reabrir"); }

    public abstract String nombre();

    protected void prohibido(String operacion) {
        throw new IllegalStateException("No se puede " + operacion + " un ticket " + nombre());
    }
}
