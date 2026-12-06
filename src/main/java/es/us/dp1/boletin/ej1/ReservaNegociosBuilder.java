package es.us.dp1.boletin.ej1;

import org.jpatterns.gof.BuilderPattern;

@BuilderPattern.ConcreteBuilder(participants = { Reserva.class })
public class ReservaNegociosBuilder extends AbstractReservaBuilder {

    @Override
    protected TipoHabitacion habitacion() { return TipoHabitacion.INDIVIDUAL; }

    @Override
    protected Regimen regimen() { return Regimen.SOLO_ALOJAMIENTO; }

    @Override
    protected String extraIncluido() { return "Wifi premium"; }
}
