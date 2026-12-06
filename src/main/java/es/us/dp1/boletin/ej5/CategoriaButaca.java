package es.us.dp1.boletin.ej5;

public enum CategoriaButaca {
    NORMAL(7.5), VIP(12.0), MOVILIDAD_REDUCIDA(6.0);

    private final double precioBase;

    CategoriaButaca(double precioBase) {
        this.precioBase = precioBase;
    }

    public double getPrecioBase() {
        return precioBase;
    }
}
