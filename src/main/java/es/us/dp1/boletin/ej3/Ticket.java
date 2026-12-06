package es.us.dp1.boletin.ej3;

import java.util.List;

// TODO anotación jpatterns
public class Ticket {

    /** Un ticket nuevo empieza en ABIERTO (y eso ya cuenta en el historial). */
    public Ticket(String titulo) {
    }

    public void asignar(String tecnico) { throw new UnsupportedOperationException("TODO"); }
    public void resolver(String solucion) { throw new UnsupportedOperationException("TODO"); }
    public void cerrar() { throw new UnsupportedOperationException("TODO"); }
    public void reabrir() { throw new UnsupportedOperationException("TODO"); }

    public String getNombreEstado() { throw new UnsupportedOperationException("TODO"); }
    public EstadoTicket getEstado() { throw new UnsupportedOperationException("TODO"); }
    public List<String> getHistorial() { throw new UnsupportedOperationException("TODO"); }
    public String getTecnico() { throw new UnsupportedOperationException("TODO"); }
    public String getSolucion() { throw new UnsupportedOperationException("TODO"); }
    public int getReaperturas() { throw new UnsupportedOperationException("TODO"); }
}
