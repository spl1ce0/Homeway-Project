package homeway;

import dataStructures.Comparator;
import java.io.Serializable;

/**
 * RankedServicesComparator Class
 * A comparator that orders Services based on their proximity (Manhattan distance) to a specific Student.
 * Prioritizes services that are closer to the student.
 * Returns a positive value if s1 is closer than s2, effectively treating closer services as "greater".
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */
public class RankedServicesComparator implements Comparator<Service> , Serializable {

    private final Student student;

    /**
     * Constructor for RankedServicesComparator.
     * @param student - The student to measure distance from
     */
    public RankedServicesComparator(Student student) {
        this.student = student;
    }

    @Override
    public int compare(Service s1, Service s2) {
        double s1DistanceToStudent = Math.abs(s1.getLoc()[0] - student.getLocation().getLoc()[0]) + Math.abs(s1.getLoc()[1] - student.getLocation().getLoc()[1]);
        double s2DistanceToStudent = Math.abs(s2.getLoc()[0] - student.getLocation().getLoc()[0]) + Math.abs(s2.getLoc()[1] - student.getLocation().getLoc()[1]);
        if (s1DistanceToStudent < s2DistanceToStudent) {
            return 1;
        } else if (s1DistanceToStudent > s2DistanceToStudent) {
            return -1;
        }
        return 0;
    }
}