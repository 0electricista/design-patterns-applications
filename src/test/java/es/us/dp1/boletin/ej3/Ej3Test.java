package es.us.dp1.boletin.ej3;

import static es.us.dp1.patrones.Fixtures.assertAnnotated;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.jpatterns.gof.StatePattern;
import org.junit.jupiter.api.Test;

class Ej3Test {

    @Test
    void anotaciones() {
        assertAnnotated(Ticket.class, StatePattern.Context.class);
        assertAnnotated(EstadoTicket.class, StatePattern.State.class);
        assertAnnotated(Abierto.class, StatePattern.ConcreteState.class);
        assertAnnotated(EnCurso.class, StatePattern.ConcreteState.class);
        assertAnnotated(Resuelto.class, StatePattern.ConcreteState.class);
        assertAnnotated(Cerrado.class, StatePattern.ConcreteState.class);
    }

    @Test
    void cicloNormal() {
        Ticket t = new Ticket("No arranca el portátil");
        assertEquals("ABIERTO", t.getNombreEstado());
        assertInstanceOf(Abierto.class, t.getEstado());
        t.asignar("Rocío");
        assertEquals("EN_CURSO", t.getNombreEstado());
        assertEquals("Rocío", t.getTecnico());
        t.asignar("Dani"); // reasignar no cambia de estado
        assertEquals("EN_CURSO", t.getNombreEstado());
        assertEquals("Dani", t.getTecnico());
        t.resolver("Cambio de cargador");
        assertEquals("RESUELTO", t.getNombreEstado());
        assertEquals("Cambio de cargador", t.getSolucion());
        t.cerrar();
        assertInstanceOf(Cerrado.class, t.getEstado());
        assertEquals(List.of("ABIERTO", "EN_CURSO", "RESUELTO", "CERRADO"), t.getHistorial());
    }

    @Test
    void operacionesProhibidas() {
        Ticket t = new Ticket("Impresora");
        assertThrows(IllegalStateException.class, () -> t.resolver("x"));
        assertThrows(IllegalStateException.class, t::reabrir);
        t.asignar("Rocío");
        assertThrows(IllegalStateException.class, t::cerrar);
        assertThrows(IllegalStateException.class, t::reabrir);
        assertThrows(IllegalArgumentException.class, () -> t.resolver(" "));
        assertEquals("EN_CURSO", t.getNombreEstado());
        t.resolver("Tóner nuevo");
        assertThrows(IllegalStateException.class, () -> t.asignar("Dani"));
        assertThrows(IllegalStateException.class, () -> t.resolver("otra"));
    }

    @Test
    void descartarDesdeAbierto() {
        Ticket t = new Ticket("Duplicado");
        t.cerrar();
        assertEquals("CERRADO", t.getNombreEstado());
        assertNull(t.getTecnico());
    }

    @Test
    void cerradoEsFinal() {
        Ticket t = new Ticket("x");
        t.cerrar();
        assertThrows(IllegalStateException.class, () -> t.asignar("a"));
        assertThrows(IllegalStateException.class, () -> t.resolver("a"));
        assertThrows(IllegalStateException.class, t::cerrar);
        assertThrows(IllegalStateException.class, t::reabrir);
        assertEquals(List.of("ABIERTO", "CERRADO"), t.getHistorial());
    }

    @Test
    void reabrirComoMaximoDosVeces() {
        Ticket t = new Ticket("Wifi intermitente");
        t.asignar("Rocío");
        t.resolver("Reinicio del router");
        t.reabrir();
        assertEquals("EN_CURSO", t.getNombreEstado());
        assertEquals("Rocío", t.getTecnico());
        assertNull(t.getSolucion(), "Al reabrir se borra la solución anterior");
        assertEquals(1, t.getReaperturas());
        t.resolver("Cambio de canal");
        t.reabrir();
        t.resolver("Router nuevo");
        assertThrows(IllegalStateException.class, t::reabrir);
        assertEquals("RESUELTO", t.getNombreEstado());
        assertEquals(2, t.getReaperturas());
    }
}
