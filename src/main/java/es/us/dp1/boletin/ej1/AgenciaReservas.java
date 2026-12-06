package es.us.dp1.boletin.ej1;

import org.jpatterns.gof.BuilderPattern;

@BuilderPattern.Director(participants = { Reserva.class, ReservaEscapadaBuilder.class,
        ReservaNegociosBuilder.class })
public class AgenciaReservas {

    public Reserva crearEscapadaFinDeSemana(String cliente) {
        return new ReservaEscapadaBuilder().paraCliente(cliente).noches(2).build();
    }

    public Reserva crearViajeNegocios(String cliente, int noches) {
        return new ReservaNegociosBuilder().paraCliente(cliente).noches(noches).build();
    }
}
