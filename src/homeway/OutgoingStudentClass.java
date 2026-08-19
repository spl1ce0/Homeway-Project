package homeway;

import java.io.Serializable;

/**
 * OutgoingStudentClass
 * Represents an "Outgoing" student.
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */
public class OutgoingStudentClass extends StudentWithVisitedServices implements Serializable {

    /**
     * Constructor for OutgoingStudentClass.
     * @param name - Name of the student
     * @param type - Type of the student (OUTGOING)
     * @param country - Origin country
     * @param home - Initial home lodging
     */
    public OutgoingStudentClass(String name, StudentType type, String country, Service home) {
        super(name, type, country, home);
    }
}