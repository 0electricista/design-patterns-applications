package es.us.dp1.boletin.ej4;

import org.jpatterns.gof.DecoratorPattern;

/** Descuenta un 20 % de TODO lo que envuelve (por eso el orden importa). */
@DecoratorPattern.ConcreteDecorator
public class DescuentoEstudiante extends ExtraCuota {

    public DescuentoEstudiante(Cuota cuota) {
        super(cuota);
        if (tieneDescuento(cuota))
            throw new IllegalArgumentException("El descuento de estudiante no es acumulable");
    }

    private static boolean tieneDescuento(Cuota c) {
        while (c instanceof ExtraCuota extra) {
            if (extra instanceof DescuentoEstudiante)
                return true;
            c = extra.getCuota();
        }
        return false;
    }

    @Override public double precio() { return super.precio() * 0.8; }
    @Override public String descripcion() { return super.descripcion() + ", descuento estudiante"; }
}
