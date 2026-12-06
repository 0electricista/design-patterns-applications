package es.us.dp1.boletin.ej1;

public enum Regimen {
    SOLO_ALOJAMIENTO(0.0), MEDIA_PENSION(20.0), PENSION_COMPLETA(35.0);

    private final double suplementoNoche;

    Regimen(double suplementoNoche) {
        this.suplementoNoche = suplementoNoche;
    }

    public double getSuplementoNoche() {
        return suplementoNoche;
    }
}
