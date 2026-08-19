package homeway;

import dataStructures.Iterator;
import homeway.exceptions.*;

/**
 * Homeway Interface
 * Defines the main facade for the application logic, managing students, services, and the bounds of the system.
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */
public interface Homeway {

    /**
     * Defines the new geographic bounding rectangle for the system.
     * @param topCornerLat - Latitude of the top-left corner
     * @param topCornerLon - Longitude of the top-left corner
     * @param bottomCornerLat - Latitude of the bottom-right corner
     * @param bottomCornerLon - Longitude of the bottom-right corner
     * @param areaName - Name of the area
     * @throws BoundAlreadyExists - if bounds are already defined
     * @throws InvalidBounds - if the coordinates are invalid
     */
    void bounds(  long topCornerLat,
                    long topCornerLon, 
                    long bottomCornerLat, 
                    long bottomCornerLon, 
                    String areaName  ) throws BoundAlreadyExists, InvalidBounds;

    /**
     * Checks if the system bounds have been defined.
     * @return true if bounds exist, false otherwise
     */
    boolean boundsExist();

    /**
     * Loads a geographic bounding rectangle from a text file.
     * @param areaName - Name of the area to load
     * @return The name of the loaded area
     * @throws BoundNotFound - if the file for the specified area is not found
     */
    String load(String areaName) throws BoundNotFound;

    /**
     * Saves the current geographic bounding rectangle to a text file.
     * @return The name of the saved area
     * @throws CurrentBoundsNotDefined - if no bounds are currently active
     */
    String save() throws CurrentBoundsNotDefined;

    /**
     * Adds a new service to the current geographic bounding rectangle.
     * @param type - Type of the service (Lodging, Eating, Leisure)
     * @param lat - Latitude of the service
     * @param lon - Longitude of the service
     * @param price - Price of the service (or menu price for Eating)
     * @param value - Capacity (for Lodging/Eating) or other value
     * @param name - Name of the service
     * @throws InvalidServiceType - if the service type string is invalid
     * @throws ServiceOutsideBounds - if the service location is outside the current bounds
     * @throws InvalidServicePrice - if the price is invalid
     * @throws InvalidDiscountPrice - if the discount price is invalid (not used in current signature but part of exceptions)
     * @throws InvalidCapacity - if the capacity is invalid
     * @throws ServiceAlreadyExists - if a service with the same name already exists
     */
    void service(String type, long lat, long lon, int price, int value, String name) throws InvalidServiceType, ServiceOutsideBounds, InvalidServicePrice, InvalidDiscountPrice, InvalidCapacity, ServiceAlreadyExists;

    /**
     * Adds a student to the current geographic bounding rectangle.
     * @param type - Type of the student (Thrifty, Bookish, Outgoing)
     * @param name - Name of the student
     * @param country - Origin country of the student
     * @param home - Name of the lodging service the student will call home
     * @return The real name of the added student
     * @throws InvalidStudentType - if the student type string is invalid
     * @throws InvalidLodgingException - if the specified home is not a valid lodging
     * @throws StudentAlreadyExistsException - if a student with the same name already exists
     * @throws ServiceIsFullException - if the home lodging is full
     */
    String student(String type, String name, String country, String home) throws InvalidStudentType, InvalidLodgingException, StudentAlreadyExistsException, ServiceIsFullException;

    /**
     * Removes a student from the current geographic bounding rectangle.
     * @param studentName - Name of the student to remove
     * @return The name of the removed student
     * @throws StudentNotFound - if the student does not exist
     */
    String leave(String studentName) throws StudentNotFound;

    /**
     * Changes the location of a student to a leisure service or eating service.
     * @param studentName - Name of the student
     * @param serviceName - Name of the target service
     * @return A record containing the student and their state (distracted or not)
     * @throws StudentNotFound - if the student does not exist
     * @throws UnknownServiceException - if the service does not exist
     * @throws InvalidServiceException - if the service type is invalid for this operation
     * @throws StudentAlreadyAtServiceException - if the student is already at the service
     * @throws ServiceIsFullException - if the target service is full
     */
    GoRecord go(String studentName, String serviceName) throws StudentNotFound, UnknownServiceException, InvalidServiceException, StudentAlreadyAtServiceException, ServiceIsFullException;

    /**
     * Changes the home of a student to a new lodging.
     * @param studentName - Name of the student
     * @param newHome - Name of the new lodging service
     * @return The student object after the move
     * @throws StudentNotFound - if the student does not exist
     * @throws LodgingNotFound - if the new home lodging does not exist
     * @throws MoveNotAcceptableException - if the move is not allowed for some reason
     * @throws StudentAlreadyAtServiceException - if the student is already living there
     * @throws ServiceIsFullException - if the new lodging is full
     */
    StudentGetter move(String studentName, String newHome) throws StudentNotFound, LodgingNotFound, MoveNotAcceptableException, StudentAlreadyAtServiceException, ServiceIsFullException;

    /**
     * Evaluates a service with a score and description.
     * @param serviceName - Name of the service to evaluate
     * @param score - Score (stars) given to the service
     * @param description - Text description of the evaluation
     * @throws InvalidServiceException - if the service does not exist
     */
    void star(String serviceName, int score, String description) throws InvalidServiceException;

    /**
     * Lists all students who are in a given service (eating or lodging).
     * @param serviceName - Name of the service
     * @return A record containing an iterator of students and the service name
     * @throws UnknownServiceException - if the service does not exist
     * @throws ServiceDoesNotControl - if the service type does not track users (e.g., Leisure)
     */
    UsersRecord users(String serviceName) throws UnknownServiceException, ServiceDoesNotControl;

    /**
     * Returns an iterator of students, either all or filtered by country.
     * @param country - "all" for all students, or a specific country name
     * @return Iterator of students
     */
    Iterator<Student> students(String country) ;

    /**
     * Returns an iterator of services ordered by their average evaluation (stars).
     * @return Iterator of services sorted by rank
     */
    Iterator<Service> ranking();

    /**
     * Lists locations visited by a specific student.
     * @param name - Name of the student
     * @return Iterator of visited services
     * @throws StudentNotFound - if the student does not exist
     * @throws IsThriftyStudentException - if the student is Thrifty (they don't track history in the same way)
     * @throws NoServicesException - if the student has not visited any services
     */
    Iterator<Service> visited(String name) throws StudentNotFound, IsThriftyStudentException, NoServicesException;

    /**
     * Lists services of a specific type with a given score that are close to the student's location.
     * @param studentName - Name of the student
     * @param type - Type of service to search for
     * @param avgEval - Target average evaluation score
     * @return Iterator of matching services
     * @throws InvalidStars - if the score is invalid
     * @throws StudentNotFound - if the student does not exist
     * @throws InvalidServiceType - if the service type is invalid
     * @throws NoServicesOfType - if no services of that type exist
     * @throws NoServicesException - if no services with the specified rank exist
     */
    Iterator<Service> ranked(String studentName, String type, int avgEval) throws InvalidStars, StudentNotFound, InvalidServiceType, NoServicesOfType, NoServicesException;

    /**
     * Lists all services that have at least one review whose description contains the specified tag.
     * @param tag - The word/tag to search for
     * @return Iterator of services containing the tag
     */
    Iterator<Service> tag(String tag);

    /**
     * Finds the most relevant service of a certain type for a specific student.
     * Relevance depends on student type (e.g., cheapest for Thrifty, highest rated for others).
     * @param studentName - Name of the student
     * @param serviceType - Type of service to find
     * @return The most relevant service found
     * @throws InvalidServiceType - if the service type is invalid
     * @throws StudentNotFound - if the student does not exist
     * @throws NoServicesOfType - if no services of the requested type exist
     */
    ServiceGetter find(String studentName, String serviceType) throws InvalidServiceType, StudentNotFound, NoServicesOfType;

    /**
     * Displays the list of services in the current geographic bounding rectangle, in order of registration.
     * @return Iterator of all services
     * @throws NoServicesException - if no services exist
     */
    Iterator<Service> services() throws NoServicesException;

    /**
     * Locates a student in the system.
     * @param name - Name of the student
     * @return The student object, which contains location information
     * @throws StudentNotFound - if the student does not exist
     */
    StudentGetter where(String name) throws StudentNotFound;

}