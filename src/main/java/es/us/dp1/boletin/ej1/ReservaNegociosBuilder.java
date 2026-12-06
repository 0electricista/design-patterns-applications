package es.us.dp1.boletin.ej1;

// TODO anotación jpatterns. Mira el enunciado: ¿qué tienen en común los dos builders? (evita duplicar código)
public class ReservaNegociosBuilder implements ReservaBuilder {

    @Override
    public ReservaBuilder paraCliente(String cliente) {
        throw new UnsupportedOperationException("TODO");
    }

    @Override
    public ReservaBuilder noches(int noches) {
        throw new UnsupportedOperationException("TODO");
    }

    @Override
    public ReservaBuilder conExtra(String extra) {
        throw new UnsupportedOperationException("TODO");
    }

    @Override
    public Reserva build() {
        throw new UnsupportedOperationException("TODO");
    }
}
