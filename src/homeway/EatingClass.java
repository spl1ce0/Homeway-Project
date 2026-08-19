package homeway;

import homeway.exceptions.InvalidCapacity;

import java.io.Serializable;

/**
 * EatingClass
 * Represents an Eating service.
 * It has a finite capacity for students.
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */
public class EatingClass extends ServiceWithCapacity implements Serializable {

    /**
     * Constructor for EatingClass.
     * @param name - Name of the eating place
     * @param type - Type of service (EATING)
     * @param lat - Latitude
     * @param lon - Longitude
     * @param price - Average menu price
     * @param value - Maximum seating capacity
     * @throws InvalidCapacity - if capacity is invalid
     */
    public EatingClass(String name, ServiceType type, long lat, long lon, int price, int value) throws InvalidCapacity {
        super(name, type, lat, lon, price, value);
    }
}