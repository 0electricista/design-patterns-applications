package es.us.dp1.boletin.ej1;

import org.jpatterns.gof.BuilderPattern;

@BuilderPattern.ConcreteBuilder(participants = { Reserva.class })
public class ReservaEscapadaBuilder extends AbstractReservaBuilder {

    @Override
    protected TipoHabitacion habitacion() { return TipoHabitacion.DOBLE; }

    @Override
    protected Regimen regimen() { return Regimen.MEDIA_PENSION; }

    @Override
    protected String extraIncluido() { return "Late checkout"; }
}
