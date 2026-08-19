package homeway;

import dataStructures.DoublyLinkedList;
import dataStructures.TwoWayIterator;
import dataStructures.TwoWayList;
import homeway.exceptions.InvalidCapacity;

/**
 * ServiceWithCapacity Abstract Class
 * Extends AbstractService to include logic for services that have a limited capacity (e.g., Lodging, Eating).
 * Manages a list of currently present students and enforces capacity constraints.
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */
abstract class ServiceWithCapacity extends AbstractService {
    private TwoWayList<Student> students;
    private int maxCapacity;

    /**
     * Constructor for ServiceWithCapacity.
     * @param name - Name of the service
     * @param type - Type of the service
     * @param latitude - Latitude coordinate
     * @param longitude - Longitude coordinate
     * @param price - Price of the service
     * @param value - Maximum capacity of the service
     * @throws InvalidCapacity - if the capacity value is less than or equal to 0
     */
    public ServiceWithCapacity(String name, ServiceType type, long latitude, long longitude, int price, int value) throws InvalidCapacity {
        super(name, type, latitude, longitude, price);
        if (value <= 0) throw new InvalidCapacity();
        this.students = new DoublyLinkedList<Student>();
        this.maxCapacity = value;
    }

    /**
     * Checks if the service has reached its maximum capacity.
     * @return true if the service is full, false otherwise
     */
    public boolean isFull() {
        return students.size() >= maxCapacity;
    }

    /**
     * Returns the maximum capacity of the service.
     * @return The capacity limit
     */
    public int getCapacity() {
        return maxCapacity;
    }

    /**
     * Adds a student to the service's current occupant list.
     * Does not check capacity; callers should verify `isFull()` first.
     * @param student - The student to add
     */
    public void addStudent(Student student) {
        students.addLast(student);
    }

    /**
     * Removes a student from the service's current occupant list.
     * @param student - The student to remove
     */
    public void removeStudent(Student student) {
        students.remove(students.indexOf(student));
    }

    /**
     * Returns an iterator over the students currently in the service.
     * @return A TwoWayIterator of students
     */
    public TwoWayIterator<Student> getStudents() {
        return this.students.twoWayiterator();
    }
}