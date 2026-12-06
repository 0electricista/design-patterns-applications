package es.us.dp1.boletin.ej2;

import static es.us.dp1.patrones.Fixtures.assertAnnotated;
import static org.junit.jupiter.api.Assertions.*;

import org.jpatterns.gof.CommandPattern;
import org.jpatterns.gof.CompositePattern;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class Ej2Test {

    private Documento doc;
    private Editor editor;

    @BeforeEach
    void setUp() {
        doc = new Documento();
        editor = new Editor();
    }

    // ---------------- Requisito A: Command ----------------

    @Test
    void a1Anotaciones() {
        assertAnnotated(Comando.class, CommandPattern.Command.class);
        assertAnnotated(InsertarTexto.class, CommandPattern.ConcreteCommand.class);
        assertAnnotated(BorrarTexto.class, CommandPattern.ConcreteCommand.class);
        assertAnnotated(Editor.class, CommandPattern.Invoker.class);
        assertAnnotated(Documento.class, CommandPattern.Receiver.class);
    }

    @Test
    void a2InsertarYDeshacer() {
        editor.ejecutar(new InsertarTexto(doc, 0, "Hola"));
        editor.ejecutar(new InsertarTexto(doc, 4, " mundo"));
        assertEquals("Hola mundo", doc.getTexto());
        editor.deshacer();
        assertEquals("Hola", doc.getTexto());
        editor.deshacer();
        assertEquals("", doc.getTexto());
        assertThrows(IllegalStateException.class, editor::deshacer);
    }

    @Test
    void a3BorrarRecuerdaLoBorrado() {
        editor.ejecutar(new InsertarTexto(doc, 0, "Examen de DP1"));
        editor.ejecutar(new BorrarTexto(doc, 6, 3));
        assertEquals("Examen DP1", doc.getTexto());
        editor.deshacer();
        assertEquals("Examen de DP1", doc.getTexto());
    }

    @Test
    void a4Rehacer() {
        editor.ejecutar(new InsertarTexto(doc, 0, "abc"));
        editor.ejecutar(new InsertarTexto(doc, 3, "def"));
        editor.deshacer();
        editor.deshacer();
        assertEquals(2, editor.numeroRehacer());
        editor.rehacer();
        assertEquals("abc", doc.getTexto());
        // Una acción nueva borra la pila de rehacer
        editor.ejecutar(new InsertarTexto(doc, 0, ">"));
        assertEquals(0, editor.numeroRehacer());
        assertThrows(IllegalStateException.class, editor::rehacer);
        assertEquals(">abc", doc.getTexto());
        assertEquals(2, editor.numeroDeshacer());
    }

    // ---------------- Requisito B: Composite ----------------

    @Test
    void b1Anotaciones() {
        assertAnnotated(Comando.class, CompositePattern.Component.class);
        assertAnnotated(InsertarTexto.class, CompositePattern.Leaf.class);
        assertAnnotated(BorrarTexto.class, CompositePattern.Leaf.class);
        assertAnnotated(Macro.class, CompositePattern.Composite.class);
    }

    @Test
    void b2MacroSeDeshaceDeGolpe() {
        editor.ejecutar(new InsertarTexto(doc, 0, "texto"));
        Macro titulo = new Macro("Formato título")
                .anadir(new InsertarTexto(doc, 0, "# "))
                .anadir(new InsertarTexto(doc, 7, " #"));
        editor.ejecutar(titulo);
        assertEquals("# texto #", doc.getTexto());
        assertEquals(2, editor.numeroDeshacer(), "La macro cuenta como UNA acción");
        editor.deshacer();
        assertEquals("texto", doc.getTexto());
    }

    @Test
    void b3MacrosAnidadasYOrdenInverso() {
        editor.ejecutar(new InsertarTexto(doc, 0, "abcdef"));
        Macro interna = new Macro("interna").anadir(new BorrarTexto(doc, 0, 1)).anadir(new BorrarTexto(doc, 0, 1));
        Macro externa = new Macro("externa").anadir(interna).anadir(new InsertarTexto(doc, 0, "X"));
        assertEquals(2, externa.getComandos().size());
        editor.ejecutar(externa);
        assertEquals("Xcdef", doc.getTexto());
        editor.deshacer();
        assertEquals("abcdef", doc.getTexto(), "Si no se deshace en orden inverso el texto queda mal");
        editor.rehacer();
        assertEquals("Xcdef", doc.getTexto());
    }
}
