package homeway;

import homeway.exceptions.*;
import java.io.Serializable;

/**
 * LodgingClass
 * Represents a Lodging service.
 * It has a finite capacity for residents.
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */
public class LodgingClass extends ServiceWithCapacity implements Serializable {

    /**
     * Constructor for LodgingClass.
     * @param name - Name of the lodging
     * @param type - Type of service (LODGING)
     * @param lat - Latitude
     * @param lon - Longitude
     * @param price - Price per night/stay
     * @param value - Maximum capacity (number of beds/rooms)
     * @throws InvalidCapacity - if capacity is invalid
     */
    public LodgingClass(String name, ServiceType type, long lat, long lon, int price, int value) throws InvalidCapacity{
        super(name, type, lat, lon, price, value);
    }
}