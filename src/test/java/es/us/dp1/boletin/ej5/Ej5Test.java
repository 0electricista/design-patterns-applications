package es.us.dp1.boletin.ej5;

import static es.us.dp1.patrones.Fixtures.assertAnnotated;
import static org.junit.jupiter.api.Assertions.*;

import org.jpatterns.gof.CompositePattern;
import org.jpatterns.gof.FlyweightPattern;
import org.junit.jupiter.api.Test;

class Ej5Test {

    private static final double DELTA = 0.001;

    /** Sala de 20 filas x 50 butacas: filas 1-2 VIP, fila 20 movilidad reducida, resto normal. */
    private Zona salaGrande(FabricaTiposButaca fabrica) {
        Zona sala = new Zona("Sala 1");
        Zona preferente = new Zona("Preferente");
        Zona patio = new Zona("Patio");
        sala.anadir(preferente).anadir(patio);
        for (int f = 1; f <= 20; f++) {
            CategoriaButaca cat = f <= 2 ? CategoriaButaca.VIP
                    : f == 20 ? CategoriaButaca.MOVILIDAD_REDUCIDA : CategoriaButaca.NORMAL;
            Zona fila = new Zona("Fila " + f);
            for (int n = 1; n <= 50; n++)
                fila.anadir(new Butaca(f, n, fabrica.obtener(cat)));
            (f <= 2 ? preferente : patio).anadir(fila);
        }
        return sala;
    }

    // ---------------- Requisito A: Flyweight ----------------

    @Test
    void a1Anotaciones() {
        assertAnnotated(TipoButaca.class, FlyweightPattern.Flyweight.class);
        assertAnnotated(FabricaTiposButaca.class, FlyweightPattern.FlyweightFactory.class);
    }

    @Test
    void a2LaFabricaReutilizaLosTipos() {
        FabricaTiposButaca fabrica = new FabricaTiposButaca();
        TipoButaca vip1 = fabrica.obtener(CategoriaButaca.VIP);
        TipoButaca vip2 = fabrica.obtener(CategoriaButaca.VIP);
        assertSame(vip1, vip2);
        assertNotSame(vip1, fabrica.obtener(CategoriaButaca.NORMAL));
        assertEquals(12.0, vip1.getPrecio(), DELTA);
        assertEquals(2, fabrica.tiposCreados());
    }

    @Test
    void a3MilButacasTresTipos() {
        FabricaTiposButaca fabrica = new FabricaTiposButaca();
        Zona sala = salaGrande(fabrica);
        assertEquals(1000, sala.capacidad());
        assertEquals(3, fabrica.tiposCreados());
    }

    @Test
    void a4EstadoExtrinseco() {
        FabricaTiposButaca fabrica = new FabricaTiposButaca();
        Butaca b = new Butaca(3, 14, fabrica.obtener(CategoriaButaca.NORMAL));
        assertEquals("NORMAL F3-14", b.getEtiqueta());
    }

    // ---------------- Requisito B: Composite ----------------

    @Test
    void b1Anotaciones() {
        assertAnnotated(ElementoSala.class, CompositePattern.Component.class);
        assertAnnotated(Butaca.class, CompositePattern.Leaf.class);
        assertAnnotated(Zona.class, CompositePattern.Composite.class);
    }

    @Test
    void b2HojaSuelta() {
        Butaca b = new Butaca(1, 1, new FabricaTiposButaca().obtener(CategoriaButaca.VIP));
        assertEquals(1, b.capacidad());
        assertEquals(1, b.butacasLibres());
        assertEquals(0.0, b.recaudacion(), DELTA);
        b.ocupar();
        assertEquals(0, b.butacasLibres());
        assertEquals(12.0, b.recaudacion(), DELTA);
        assertThrows(IllegalStateException.class, b::ocupar);
    }

    @Test
    void b3TotalesRecursivos() {
        FabricaTiposButaca fabrica = new FabricaTiposButaca();
        Zona sala = salaGrande(fabrica);
        // Ocupamos 3 VIP y 2 de movilidad reducida
        for (int i = 0; i < 3; i++)
            sala.buscarLibre(CategoriaButaca.VIP).orElseThrow().ocupar();
        for (int i = 0; i < 2; i++)
            sala.buscarLibre(CategoriaButaca.MOVILIDAD_REDUCIDA).orElseThrow().ocupar();
        assertEquals(995, sala.butacasLibres());
        assertEquals(3 * 12.0 + 2 * 6.0, sala.recaudacion(), DELTA);
        assertEquals("VIP F1-4", sala.buscarLibre(CategoriaButaca.VIP).orElseThrow().getEtiqueta());
    }

    @Test
    void b4ZonaVaciaYSinHueco() {
        Zona vacia = new Zona("Vacía");
        assertEquals(0, vacia.capacidad());
        assertTrue(vacia.buscarLibre(CategoriaButaca.NORMAL).isEmpty());
        FabricaTiposButaca fabrica = new FabricaTiposButaca();
        Zona fila = new Zona("Fila 1").anadir(new Butaca(1, 1, fabrica.obtener(CategoriaButaca.NORMAL)));
        fila.buscarLibre(CategoriaButaca.NORMAL).orElseThrow().ocupar();
        assertTrue(fila.buscarLibre(CategoriaButaca.NORMAL).isEmpty());
        assertThrows(IllegalArgumentException.class, () -> fila.anadir(fila));
    }
}
