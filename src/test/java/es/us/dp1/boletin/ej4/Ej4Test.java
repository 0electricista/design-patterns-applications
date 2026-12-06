package es.us.dp1.boletin.ej4;

import static es.us.dp1.patrones.Fixtures.assertAnnotated;
import static org.junit.jupiter.api.Assertions.*;

import org.jpatterns.gof.DecoratorPattern;
import org.junit.jupiter.api.Test;

class Ej4Test {

    private static final double DELTA = 0.001;

    @Test
    void anotaciones() {
        assertAnnotated(Cuota.class, DecoratorPattern.Component.class);
        assertAnnotated(CuotaBasica.class, DecoratorPattern.ConcreteComponent.class);
        assertAnnotated(CuotaPremium.class, DecoratorPattern.ConcreteComponent.class);
        assertAnnotated(ExtraCuota.class, DecoratorPattern.Decorator.class);
        assertAnnotated(Piscina.class, DecoratorPattern.ConcreteDecorator.class);
        assertAnnotated(EntrenadorPersonal.class, DecoratorPattern.ConcreteDecorator.class);
        assertAnnotated(DescuentoEstudiante.class, DecoratorPattern.ConcreteDecorator.class);
    }

    @Test
    void cuotasBase() {
        assertEquals(30.0, new CuotaBasica().precio(), DELTA);
        assertEquals("Cuota básica", new CuotaBasica().descripcion());
        assertEquals(50.0, new CuotaPremium().precio(), DELTA);
    }

    @Test
    void extrasAcumulables() {
        Cuota c = new EntrenadorPersonal(new Piscina(new CuotaBasica()), 2);
        assertEquals(30 + 12 + 40, c.precio(), DELTA);
        assertEquals("Cuota básica, piscina, entrenador personal (2 sesiones)", c.descripcion());
        assertTrue(c instanceof ExtraCuota, "Un extra debe ser una Cuota que envuelve a otra");
    }

    @Test
    void elMismoExtraPuedeRepetirse() {
        Cuota c = new Piscina(new Piscina(new CuotaPremium()));
        assertEquals(74.0, c.precio(), DELTA);
    }

    @Test
    void elOrdenDelDescuentoImporta() {
        Cuota descuentoDentro = new Piscina(new DescuentoEstudiante(new CuotaBasica()));
        Cuota descuentoFuera = new DescuentoEstudiante(new Piscina(new CuotaBasica()));
        assertEquals(30 * 0.8 + 12, descuentoDentro.precio(), DELTA);  // 36.0
        assertEquals((30 + 12) * 0.8, descuentoFuera.precio(), DELTA); // 33.6
        assertEquals("Cuota básica, piscina, descuento estudiante", descuentoFuera.descripcion());
    }

    @Test
    void validaciones() {
        assertThrows(IllegalArgumentException.class, () -> new EntrenadorPersonal(new CuotaBasica(), 0));
        assertThrows(IllegalArgumentException.class, () -> new Piscina(null));
        assertThrows(IllegalArgumentException.class,
                () -> new DescuentoEstudiante(new Piscina(new DescuentoEstudiante(new CuotaBasica()))));
    }
}
