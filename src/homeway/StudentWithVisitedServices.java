package homeway;

import dataStructures.DoublyLinkedList;
import dataStructures.List;
import dataStructures.TwoWayList;

/**
 * StudentWithVisitedServices Class
 * An extension of AbstractStudent that maintains a history of visited services.
 * Used by student types like 'Bookish' and 'Outgoing' that need to track their history.
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */
public class StudentWithVisitedServices extends AbstractStudent {
    private TwoWayList<Service> visitedServices;

    /**
     * Constructor for StudentWithVisitedServices.
     * @param name - Name of the student
     * @param type - Type of the student
     * @param country - Origin country
     * @param home - Home lodging service
     */
    public StudentWithVisitedServices(String name, StudentType type, String country, Service home) {
        super(name, type, country, home);
        this.visitedServices = new DoublyLinkedList<Service>();
    }

    /**
     * Adds a service to the visited history if it hasn't been visited before.
     * @param service - The service to add to history
     */
    public void addVisitedService(Service service) {
        if (visitedServices.indexOf(service) == -1) {
            visitedServices.addLast(service);
        }
    }

    /**
     * Returns the list of unique services visited by this student.
     * @return List of visited services
     */
    public List<Service> getVisitedServices() {
        return visitedServices;
    }

}