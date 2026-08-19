/**
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */

package homeway;

import java.io.Serializable;

/**
 * ThriftyStudentClass
 * Represents a "Thrifty" student.
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */
public class ThriftyStudentClass extends AbstractStudent implements Serializable {
    private Service cheapestEating;
    private Service cheapestLodging;

    /**
     * Constructor for ThriftyStudentClass.
     * @param name - Name of the student
     * @param type - Type of the student (THRIFTY)
     * @param originCountry - Origin country
     * @param home - Initial home lodging
     */
    public ThriftyStudentClass(String name, StudentType type, String originCountry, Service home) {
        super(name, type, originCountry, home);
        cheapestEating = null;
        cheapestLodging = null;
    }

    /**
     * Retrieves the cheapest service of a specific type found by this student.
     * @param type - The type of service ("eating" or "lodging")
     * @return The cheapest service found, or null if none recorded
     */
    public Service getCheapest(String type){
        if(type.equals("eating")){
            return cheapestEating;
        } else if(type.equals("lodging")){
            return cheapestLodging;
        } else {
            return null;
        }
    }

    /**
     * Updates the cheapest service variable if the provided service is indeed cheaper or new.
     * Logic for determining "cheaper" is typically handled by the caller (BoundsClass) before calling this setter,
     * or this setter simply accepts the new best option.
     * @param service - The new cheapest service to record
     */
    public void setCheapest(Service service){
        switch (service.getType()) {
            case ServiceType.LODGING -> cheapestLodging = service;
            case ServiceType.EATING -> cheapestEating = service;
            default -> {break;}
        }
    }
}