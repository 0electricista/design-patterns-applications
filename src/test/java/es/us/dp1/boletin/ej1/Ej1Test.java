package es.us.dp1.boletin.ej1;

import static es.us.dp1.patrones.Fixtures.assertAnnotated;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.jpatterns.gof.BuilderPattern;
import org.jpatterns.gof.PrototypePattern;
import org.junit.jupiter.api.Test;

class Ej1Test {

    private static final double DELTA = 0.001;

    // ---------------- Requisito A: Builder ----------------

    @Test
    void a1Anotaciones() {
        assertAnnotated(ReservaBuilder.class, BuilderPattern.Builder.class);
        assertAnnotated(ReservaEscapadaBuilder.class, BuilderPattern.ConcreteBuilder.class);
        assertAnnotated(ReservaNegociosBuilder.class, BuilderPattern.ConcreteBuilder.class);
        assertAnnotated(AgenciaReservas.class, BuilderPattern.Director.class);
        assertAnnotated(Reserva.class, BuilderPattern.Product.class);
    }

    @Test
    void a2Escapada() {
        Reserva r = new ReservaEscapadaBuilder().paraCliente("Marta").noches(3).conExtra("Cena romántica").build();
        assertEquals("Marta", r.getCliente());
        assertEquals(TipoHabitacion.DOBLE, r.getHabitacion());
        assertEquals(Regimen.MEDIA_PENSION, r.getRegimen());
        assertEquals(List.of("Late checkout", "Cena romántica"), r.getExtras());
        assertEquals(3 * (90 + 20) + 2 * 15, r.precioTotal(), DELTA); // 360
    }

    @Test
    void a3Negocios() {
        Reserva r = new ReservaNegociosBuilder().paraCliente("Pablo").noches(4).build();
        assertEquals(TipoHabitacion.INDIVIDUAL, r.getHabitacion());
        assertEquals(Regimen.SOLO_ALOJAMIENTO, r.getRegimen());
        assertEquals(List.of("Wifi premium"), r.getExtras());
        assertEquals(4 * 60 + 15, r.precioTotal(), DELTA); // 255
    }

    @Test
    void a4Validaciones() {
        assertThrows(IllegalStateException.class, () -> new ReservaEscapadaBuilder().noches(2).build());
        assertThrows(IllegalStateException.class,
                () -> new ReservaEscapadaBuilder().paraCliente("  ").noches(2).build());
        assertThrows(IllegalStateException.class, () -> new ReservaNegociosBuilder().paraCliente("Ana").build());
    }

    @Test
    void a5Director() {
        AgenciaReservas agencia = new AgenciaReservas();
        Reserva finde = agencia.crearEscapadaFinDeSemana("Lucía");
        assertEquals(2, finde.getNoches());
        assertEquals(TipoHabitacion.DOBLE, finde.getHabitacion());
        assertEquals(2 * 110 + 15, finde.precioTotal(), DELTA);

        Reserva viaje = agencia.crearViajeNegocios("Iván", 5);
        assertEquals(5, viaje.getNoches());
        assertEquals(TipoHabitacion.INDIVIDUAL, viaje.getHabitacion());
    }

    // ---------------- Requisito B: Prototype ----------------

    @Test
    void b1Anotaciones() {
        assertAnnotated(Reserva.class, PrototypePattern.ConcretePrototype.class);
    }

    @Test
    void b2CloneProfundo() {
        Reserva original = new ReservaEscapadaBuilder().paraCliente("Marta").noches(2).build();
        Reserva copia = original.clone();
        assertNotSame(original, copia);
        assertEquals(original.getCliente(), copia.getCliente());
        assertEquals(original.precioTotal(), copia.precioTotal(), DELTA);
        assertNotSame(original.getExtras(), copia.getExtras(), "La lista de extras debe ser otra");
        copia.getExtras().add("Parking");
        assertEquals(1, original.getExtras().size(), "Cambiar la copia no debe tocar el original");
    }

    @Test
    void b3Catalogo() {
        CatalogoPlantillas catalogo = new CatalogoPlantillas();
        Reserva plantilla = new ReservaNegociosBuilder().paraCliente("PLANTILLA").noches(3).conExtra("Parking").build();
        catalogo.registrar("congreso", plantilla);

        Reserva r1 = catalogo.crearDesde("congreso", "Elena");
        Reserva r2 = catalogo.crearDesde("congreso", "Jorge");
        assertEquals("Elena", r1.getCliente());
        assertEquals("Jorge", r2.getCliente());
        assertEquals(3, r1.getNoches());
        assertEquals(List.of("Wifi premium", "Parking"), r2.getExtras());
        assertNotSame(r1, r2);

        r1.getExtras().add("Desayuno");
        assertEquals(2, catalogo.crearDesde("congreso", "X").getExtras().size(),
                "Las copias no pueden modificar la plantilla");
        plantilla.setNoches(10);
        assertEquals(3, catalogo.crearDesde("congreso", "X").getNoches(),
                "Modificar el objeto registrado después tampoco debe cambiar la plantilla");

        assertThrows(IllegalArgumentException.class, () -> catalogo.crearDesde("boda", "Ana"));
    }
}
