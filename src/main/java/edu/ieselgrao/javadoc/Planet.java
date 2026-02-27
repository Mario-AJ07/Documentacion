package edu.ieselgrao.javadoc;
import java.time.LocalDate;

/**
 * Representa un planeta y sus multiples caracteristicas
*/
public class Planet {
    // Constants for error messages
    public static final String INVALID_NAME = "[ERROR] Name cannot be null or empty";
    public static final String INVALID_NUMBER_OF_MOONS = "[ERROR] Number of moons cannot be negative";
    public static final String INVALID_MASS = "[ERROR] Mass cannot be less than 10e23 kg";
    public static final String INVALID_RADIUS = "[ERROR] Radius cannot be less than 500 km";
    public static final String INVALID_GRAVITY = "[ERROR] Gravity cannot be negative or zero";
    public static final String INVALID_LAST_ALBEDO_MEASUREMENT = "[ERROR] Last albedo measurement cannot be null or in the future";
    public static final String INVALID_PLANET_TYPE = "[ERROR] Invalid planet type";

    // Constants for minimum values
    private static final double MIN_MASS = 5.97e22;
    private static final double MIN_RADIUS = 500;

    // Attributes
    private String name;
    private int numberOfMoons;
    private double mass;
    private double radius;
    private double gravity;
    private LocalDate lastAlbedoMeasurement;
    private boolean hasRings;
    private Atmosphere atmosphere;
    private PlanetType type;

    /**
     * constructor basico con las caracteristicas de los planetas excepto la atmósfera
     * @param name nombre del planeta
     * @param gravity gravedad el planeta
     * @param numberOfMoons numero de lunas del planeta
     * @param hasRings si el planeta tiene anillos
     * @param mass masa del planeta
     * @param radius radio del planeta
     * @param type tipo del planeta
     * @param lastAlbedoMeasurement última fecha del albedo
     */

    public Planet(String name, int numberOfMoons, double mass, double radius, double gravity, LocalDate lastAlbedoMeasurement, boolean hasRings, PlanetType type) {
        setName(name);
        setNumberOfMoons(numberOfMoons);
        setMass(mass);
        setRadius(radius);
        setGravity(gravity);
        setLastAlbedoMeasurement(lastAlbedoMeasurement);
        setHasRings(hasRings);
        setType(type);

        atmosphere = null;
    }

    /**
     * Constructo mas detallado con el atributo atmósfera
     * @param name nombre del planeta
     * @param numberOfMoons número de lunas del planeta
     * @param mass masa del planeta
     * @param radius radio del planeta
     * @param gravity gravedad el planeta
     * @param lastAlbedoMeasurement última fecha del albedo
     * @param hasRings si tiene anillos el planeta
     * @param type tipo del planeta
     * @param composition composición química de la atmósfera
     * @param lastObservation última observación de la atmósfera
     * @param airQuality calidad del aire de la atmosfera
     * @param pressure presión de la atmósfera
     * @param density densidad de la atmósfera
     * @param hasClouds si hay nubes
     */
    public Planet(String name, int numberOfMoons, double mass, double radius, double gravity, LocalDate lastAlbedoMeasurement, boolean hasRings, PlanetType type, String composition, LocalDate lastObservation, int airQuality, double pressure, double density, boolean hasClouds) {
        setName(name);
        setNumberOfMoons(numberOfMoons);
        setMass(mass);
        setRadius(radius);
        setGravity(gravity);
        setLastAlbedoMeasurement(lastAlbedoMeasurement);
        setHasRings(hasRings);
        setType(type);

        try {
            setAtmosphere(composition, lastObservation, airQuality, pressure, density, hasClouds);
        } catch (IllegalArgumentException e) {
            this.atmosphere = null;
        }
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    /**
     * Establece el nombre del planeta
     * @param name nombre del planeta
     * @throws IllegalArgumentException si el nombre del planeta es nulo o está vacío
     */
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(INVALID_NAME);
        }
        this.name = name;
    }

    public int getNumberOfMoons() {
        return numberOfMoons;
    }

    /**
     * Establece el numero de lunas
     * @param numberOfMoons numero de lunas del planeta
     * @throws IllegalArgumentException si el numero de lunas es menor que 0
     */
    public void setNumberOfMoons(int numberOfMoons) {
        if (numberOfMoons < 0) {
            throw new IllegalArgumentException(INVALID_NUMBER_OF_MOONS);
        }
        this.numberOfMoons = numberOfMoons;
    }

    public double getMass() {
        return mass;
    }

    /**
     * Establece el número de la masa del planeta
     * @param mass masa del planeta
     * @throws IllegalArgumentException Si la masa del planeta esta por debajo del mínimo
     */
    public void setMass(double mass) {
        if (mass < MIN_MASS) {
            throw new IllegalArgumentException(INVALID_MASS);
        }
        this.mass = mass;
    }
    public double getRadius() {
        return radius;
    }

    /**
     * Establece el número del radio del planeta
     * @param radius radio del planeta
     * @throws IllegalArgumentException Si el radio del planeta esta por debajo del mínimo
     */
    public void setRadius(double radius) {
        if (radius < MIN_RADIUS) {
            throw new IllegalArgumentException(INVALID_RADIUS);
        }
        this.radius = radius;
    }
    public double getGravity() {
        return gravity;
    }

    /**
     * Establece la cantidad de gravedad que tendra el planeta
     * @param gravity gravedad del planeta > 0
     * @throws IllegalArgumentException Si la gravedad del planeta es igual o menor que 0
     */
    public void setGravity(double gravity) {
        if (gravity <= 0) {
            throw new IllegalArgumentException(INVALID_GRAVITY);
        }
        this.gravity = gravity;
    }

    public LocalDate getLastAlbedoMeasurement() {
        return lastAlbedoMeasurement;
    }

    /**
     * Establece la fecha de la última medición del albedo.
     * @param lastAlbedoMeasurement
     * @throws IllegalArgumentException si la fecha es null
     */

    public void setLastAlbedoMeasurement(LocalDate lastAlbedoMeasurement) {
        // last albedo measurement is allowed to be today (LocalDate.now())
        if (lastAlbedoMeasurement == null || lastAlbedoMeasurement.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException(INVALID_LAST_ALBEDO_MEASUREMENT);
        }
        this.lastAlbedoMeasurement = lastAlbedoMeasurement;
    }
    public boolean hasRings() {
        return hasRings;
    }

    /**
     * Establece si el planeta tiene anillos.
     * @param hasRings es verdadero si el planeta tiene anillos.
     */
    public void setHasRings(boolean hasRings) {
        this.hasRings = hasRings;
    }
    public Atmosphere getAtmosphere() {
        return atmosphere;
    }
    /**
     * Crea una atmósfera al planeta
     * @throws IllegalArgumentException si la atmosfera no es valida
     */
    public void setAtmosphere(String composition, LocalDate lastObservation, int airQuality, double pressure, double density, boolean hasClouds) {
        // Can propagate IllegalArgumentException
        atmosphere = new Atmosphere(composition, lastObservation, airQuality, pressure, density, hasClouds);
    }

    public PlanetType getType() {
        return type;
    }

    /**
     * Establece el tipo de planeta.
     * @param type (tipo del planeta)
     * @throws IllegalArgumentException si el tipo del planeta es nulo
     */
    public void setType(PlanetType type) {
        if (type == null) {
            throw new IllegalArgumentException(INVALID_PLANET_TYPE);
        }
        this.type = type;
    }





}
