package homeway;

import dataStructures.Predicate;
import java.io.Serializable;

/**
 * ServiceHasTag Predicate
 * A predicate that filters services based on whether they contain a specific tag in their evaluations.
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */
class ServiceHasTag implements Predicate<Service>, Serializable {

    private char[] tag;

    /**
     * Constructor for ServiceHasTag.
     * @param tag - The character array of the tag to search for
     */
    public ServiceHasTag(char[] tag){
        this.tag=tag;
    }

    @Override
    public boolean check(Service service) {
        return service.findTag(tag);
    }
}