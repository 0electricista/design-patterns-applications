package es.us.dp1.boletin.ej1;

public enum TipoHabitacion {
    INDIVIDUAL(60.0), DOBLE(90.0), SUITE(200.0);

    private final double precioNoche;

    TipoHabitacion(double precioNoche) {
        this.precioNoche = precioNoche;
    }

    public double getPrecioNoche() {
        return precioNoche;
    }
}
