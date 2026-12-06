package es.us.dp1.boletin.ej3;

import java.util.ArrayList;
import java.util.List;

import org.jpatterns.gof.StatePattern;

@StatePattern.Context
public class Ticket {

    private final String titulo;
    private EstadoTicket estado;
    private String tecnico;
    private String solucion;
    private int reaperturas;
    private final List<String> historial = new ArrayList<>();

    public Ticket(String titulo) {
        this.titulo = titulo;
        cambiarEstado(new Abierto());
    }

    // ---- Operaciones: el Context solo delega ----
    public void asignar(String tecnico) { estado.asignar(this, tecnico); }
    public void resolver(String solucion) { estado.resolver(this, solucion); }
    public void cerrar() { estado.cerrar(this); }
    public void reabrir() { estado.reabrir(this); }

    void cambiarEstado(EstadoTicket nuevo) {
        this.estado = nuevo;
        historial.add(nuevo.nombre());
    }

    public String getNombreEstado() { return estado.nombre(); }
    public EstadoTicket getEstado() { return estado; }
    public List<String> getHistorial() { return List.copyOf(historial); }
    public String getTitulo() { return titulo; }
    public String getTecnico() { return tecnico; }
    void setTecnico(String tecnico) { this.tecnico = tecnico; }
    public String getSolucion() { return solucion; }
    void setSolucion(String solucion) { this.solucion = solucion; }
    public int getReaperturas() { return reaperturas; }
    void setReaperturas(int reaperturas) { this.reaperturas = reaperturas; }
}
