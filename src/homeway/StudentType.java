/**
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */

package homeway;

import java.io.Serializable;

/**
 * StudentType Enum
 * Enumerates the different personality types of students in the system.
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */
public enum StudentType implements Serializable {
    /**
     * Represents a bookish student.
     */
    BOOKISH("bookish"),
    
    /**
     * Represents an outgoing student.
     */
    OUTGOING("outgoing"),
    
    /**
     * Represents a thrifty student.
     */
    THRIFTY("thrifty");

    private final String value;

    /**
     * Constructor for StudentType.
     * @param value - The string representation of the student type
     */
    StudentType(String value) {
        this.value = value;
    }

    /**
     * Returns the string representation of the student type.
     * @return The student type name as a String
     */
    public String getValue() {
        return value;
    }

    /**
     * Converts a string value to the corresponding StudentType enum constant.
     * @param value - The string representation to convert
     * @return The matching StudentType
     * @throws IllegalArgumentException - if no matching type is found
     */
    public static StudentType fromString(String value) {
        for (StudentType type : StudentType.values()) {
            if (type.getValue().equalsIgnoreCase(value)) {
                return type;
            }
        }
        throw new IllegalArgumentException();
    }
}