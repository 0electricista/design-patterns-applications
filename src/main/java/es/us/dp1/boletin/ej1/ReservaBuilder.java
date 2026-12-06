package es.us.dp1.boletin.ej1;

// TODO anotación jpatterns
public interface ReservaBuilder {
    ReservaBuilder paraCliente(String cliente);
    ReservaBuilder noches(int noches);
    ReservaBuilder conExtra(String extra);
    Reserva build();
}
