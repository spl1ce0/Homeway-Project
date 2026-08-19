package homeway;

/**
 * Student Interface
 * Extends the read-only StudentGetter to include mutator methods for managing student state.
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */
public interface Student extends StudentGetter {

    /**
     * Updates the student's current location.
     * @param location - The new Service object representing the current location
     */
    void setLocation(Service location);

    /**
     * Updates the student's home lodging.
     * @param home - The new Service object representing the home
     */
    void setHome(Service home);
}