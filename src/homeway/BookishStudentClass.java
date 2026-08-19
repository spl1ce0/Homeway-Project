package homeway;

import java.io.Serializable;

/**
 * BookishStudentClass
 * Represents a "Bookish" student.
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */
public class BookishStudentClass extends StudentWithVisitedServices implements Serializable {

    /**
     * Constructor for BookishStudentClass.
     * @param name - Name of the student
     * @param type - Type of the student (BOOKISH)
     * @param country - Origin country
     * @param home - Initial home lodging
     */
    public BookishStudentClass(String name, StudentType type, String country, Service home) {
        super(name, type, country, home);
    }
    
}