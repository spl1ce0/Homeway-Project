package homeway;

import dataStructures.Comparator;
import java.io.Serializable;

/**
 * ServicesComparator Class
 * A comparator for Services that orders them based on their average evaluation (stars).
 * Orders in descending order (highest rated first).
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */
public class ServicesComparator implements Comparator<Service>, Serializable {

    @Override
    public int compare(Service s1, Service s2) {

        return s2.getAverageEval() - (s1.getAverageEval());
    }
}