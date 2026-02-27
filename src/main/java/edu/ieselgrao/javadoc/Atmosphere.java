package edu.ieselgrao.javadoc;
import java.time.LocalDate;

/**
 * Representa la atmosfera de un planeta con sus multiples atributos
 */
public class Atmosphere {
    // Constants for error messages
    public static final String INVALID_COMPOSITION = "[ERROR] Composition cannot be null or empty";
    public static final String INVALID_LAST_OBSERVATION = "[ERROR] Last observation cannot be null or in the future";
    public static final String INVALID_PRESSURE = "[ERROR] Pressure cannot be negative";
    public static final String INVALID_DENSITY = "[ERROR] Density cannot be negative";

    // Attributes
    private String composition;
    private LocalDate lastObservation;
    private int airQuality;
    private double pressure;
    private double density;
    private boolean hasClouds;

    /**
     * Construye una atmósfera con todas sus propiedades.
     * @param composition composicion quimica del aire
     * @param lastObservation
     * @param airQuality calidad del aire de la atmósfera
     * @param pressure presion de la atmósfera
     * @param density densidad de la atmósfera
     * @param hasClouds indica si hay nubes presentes
     */
    public Atmosphere(String composition, LocalDate lastObservation, int airQuality, double pressure, double density, boolean hasClouds) {
        setComposition(composition);
        setLastObservation(lastObservation);
        setAirQuality(airQuality);
        setPressure(pressure);
        setDensity(density);
        setHasClouds(hasClouds);
    }

    // Getters and setters
    public String getComposition() {
        return composition;
    }
    /**
     * Establece la composición química de la atmósfera.
     * @param composition cadena de composición, se permiten letras, números, comas y espacios
     * @throws IllegalArgumentException si la composición es nula, está vacía o no es válida
     */
    public void setComposition(String composition) {
        if (composition == null || composition.trim().isEmpty() || !composition.matches("[a-zA-Z0-9, ]+")) {
            throw new IllegalArgumentException(INVALID_COMPOSITION);
        }
        this.composition = composition;
    }

    public LocalDate getLastObservation() {
        return lastObservation;
    }

    /**
     * Establece la fecha de la última observación atmosférica.
     * @param lastObservation fecha de observación no nula
     * @throws IllegalArgumentException si la fecha es inválida
     */
    public void setLastObservation(LocalDate lastObservation) {
        // LocalDate.now() can be setted
        if (lastObservation == null || lastObservation.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException(INVALID_LAST_OBSERVATION);
        }
        this.lastObservation = lastObservation;
    }

    public int getAirQuality() {
        return airQuality;
    }

    public void setAirQuality(int airQuality) {
        // Adjust to range [0, 100]
        if (airQuality < 0) {
            this.airQuality = 0;
        } else if (airQuality > 100) {
            this.airQuality = 100;
        } else {
            this.airQuality = airQuality;
        }
    }


    public double getPressure() {
        return pressure;
    }
    /**
     * Establece la presión atmosférica.
     *
     * @param pressure valor de la presión atmósferica, debe ser >= 0
     * @throws IllegalArgumentException si es < 0
     */
    public void setPressure(double pressure) {
        if (pressure < 0) {
            throw new IllegalArgumentException(INVALID_PRESSURE);
        }
        this.pressure = pressure;
    }

    public double getDensity() {
        return density;
    }

    /**
     * Establece la densidad atmosférica.
     * @param density el valor de la densidad debe de ser >= 0
     * @throws IllegalArgumentException si es < 0
     */
    public void setDensity(double density) {
        if (density < 0) {
            throw new IllegalArgumentException(INVALID_DENSITY);
        }
        this.density = density;
    }
    public boolean hasClouds() {
        return hasClouds;
    }

    /**
     * Establece si la atmósfera tiene nubes.
     * @param hasClouds es verdadero si hay nubes
     */
    public void setHasClouds(boolean hasClouds) {
        this.hasClouds = hasClouds;
    }

}
