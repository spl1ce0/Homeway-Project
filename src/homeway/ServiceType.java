/**
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */

package homeway;

import java.io.Serializable;

/**
 * ServiceType Enum
 * Enumerates the different types of services available in the system.
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */
public enum ServiceType implements Serializable {
    /**
     * Represents a lodging service.
     */
    LODGING("lodging"),
    
    /**
     * Represents a leisure service.
     */
    LEISURE("leisure"),
    
    /**
     * Represents an eating service.
     */
    EATING("eating");

    private final String value;

    /**
     * Constructor for ServiceType.
     * @param value - The string representation of the service type
     */
    ServiceType(String value) {
        this.value = value;
    }

    /**
     * Returns the string representation of the service type.
     * @return The service type name as a String
     */
    public String getValue() {
        return value;
    }

    /**
     * Converts a string value to the corresponding ServiceType enum constant.
     * @param value - The string representation to convert
     * @return The matching ServiceType
     * @throws IllegalArgumentException - if no matching type is found
     */
    public static ServiceType fromString(String value) {
        for (ServiceType type : ServiceType.values()) {
            if (type.getValue().equalsIgnoreCase(value)) {
                return type;
            }
        }
        throw new IllegalArgumentException();
    }
}