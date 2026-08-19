package homeway;
import dataStructures.*;
import homeway.exceptions.*;

/**
 * Bounds Interface
 * Represents a defined geographic area (bounding box) containing services and students.
 * It acts as the core data container and logic engine for a specific region in the system.
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */
public interface Bounds {

    /**
     * Checks if a specific coordinate point is inside the geographic bounds.
     * @param lat - Latitude of the point
     * @param lon - Longitude of the point
     * @return true if the point is inside the bounds, false otherwise
     */
    boolean isInside(long lat, long lon);  

    /**
     * Adds a new service to this bounded area.
     * @param service - The service object to add
     * @throws ServiceAlreadyExists - if a service with the same name already exists
     */
    void addService(Service service) throws ServiceAlreadyExists;

    /**
     * Retrieves the name of this geographic area.
     * @return The area name
     */
    String getAreaName();

    /**
     * Returns an iterator of all services in this area, typically in order of registration.
     * @return Iterator of services
     */
    Iterator<Service> servicesIterator();

    /**
     * Adds a student to this bounded area.
     * @param student - The student object to add
     * @throws StudentAlreadyExistsException - if a student with the same name already exists
     */
    void addStudent(Student student) throws StudentAlreadyExistsException;

    /**
     * Removes a student from this bounded area.
     * @param student - The student object to remove
     */
    void removeStudent(Student student);

    /**
     * Returns an iterator of students in this area.
     * @param country - "all" to list every student, or a specific country name to filter
     * @return Iterator of students
     */
    Iterator<Student> studentsIterator(String country);

    /**
     * Updates a student's current location to a new service.
     * Also triggers any side effects of the move like updating visited history or checking for cheaper options.
     * @param student - The student moving
     * @param service - The destination service
     */
    void changeStudentLoc(Student student, Service service);

    /**
     * Updates a student's home location.
     * @param student - The student moving
     * @param service - The new home service (must be Lodging)
     */
    void changeStudentHome(Student student, Service service);

    /**
     * Retrieves the current location (Service) of a specific student.
     * @param studentName - Name of the student
     * @return The Service where the student is currently located
     * @throws StudentNotFound - if the student is not in this area
     */
    Service getStudentLoc(String studentName) throws StudentNotFound;

    /**
     * Returns an iterator of services visited by a specific student.
     * @param name - Name of the student
     * @return Iterator of visited services
     * @throws StudentNotFound - if the student does not exist
     * @throws IsThriftyStudentException - if the student type (Thrifty) does not support this operation
     * @throws NoServicesException - if the student has no visited history
     */
    Iterator<Service> visitedIterator(String name) throws StudentNotFound, IsThriftyStudentException, NoServicesException;

    /**
     * Adds an evaluation (rating and description) to a service.
     * @param serviceName - Name of the service to evaluate
     * @param value - The rating score (stars)
     * @param description - The text description of the evaluation
     * @throws InvalidServiceException - if the service does not exist
     */
    void evalService(String serviceName, int value, String description) throws InvalidServiceException;

    /**
     * Returns an iterator of all services, sorted by their rank (average evaluation).
     * @return Iterator of services sorted by rank
     */
    Iterator<Service> rankingServicesIterator();

    /**
     * Returns an iterator of services of a specific type and rating, sorted by proximity to the student.
     * @param student - The student for whom the proximity is calculated
     * @param serviceType - The type of service to filter by
     * @param avgEval - The exact average evaluation score to filter by
     * @return Iterator of matching services
     * @throws NoServicesOfType - if no services of that type exist in the area
     * @throws NoServicesException - if no services with that specific rating exist
     */
    Iterator<Service> rankedServicesIterator(Student student, ServiceType serviceType, int avgEval) throws NoServicesOfType, NoServicesException;

    /**
     * Returns an iterator of services that contain a specific tag in their evaluation descriptions.
     * @param tag - The character array of the tag to search for
     * @return Iterator of services containing the tag
     */
    Iterator<Service> getServicesWithTag(char[] tag);

    /**
     * Retrieves the most "relevant" service for a student based on their type.
     * (e.g., lowest price for Thrifty, highest rank for others).
     * @param student - The student requesting the recommendation
     * @param serviceType - The type of service desired
     * @return The most relevant Service found
     * @throws NoServicesOfType - if no services of the requested type exist
     */
    Service getRelevantService(Student student, ServiceType serviceType) throws NoServicesOfType;

    /**
     * Retrieves a service object by its name.
     * @param serviceName - The name of the service
     * @return The Service object
     * @throws InvalidServiceException - if the service is not found
     */
    Service getService(String serviceName) throws InvalidServiceException;

    /**
     * Retrieves a student object by its name.
     * @param name - The name of the student
     * @return The Student object
     * @throws StudentNotFound - if the student is not found
     */
    Student getStudent(String name) throws StudentNotFound;
}