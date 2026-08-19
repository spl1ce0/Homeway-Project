/**
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */

package homeway;

/**
 * StudentGetter Interface
 * Defines the read-only public interface for accessing student information.
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */
public interface StudentGetter {

    /**
     * Returns the unique name of the student.
     * @return The name of the student
     */
    String getName();

    /**
     * Returns the type of the student (THRIFTY, BOOKISH, OUTGOING).
     * @return The StudentType enum value
     */
    StudentType getType();

    /**
     * Returns the lodging service that the student considers home.
     * @return The Service object representing the student's home
     */
    Service getHome();

    /**
     * Returns the service where the student is currently located.
     * @return The Service object representing the current location
     */
    Service getLocation();

    /**
     * Returns the country of origin of the student.
     * @return The name of the country
     */
    String getOriginCountry();
}