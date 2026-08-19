package homeway;

/**
 * Service Interface
 * Extends the read-only ServiceGetter to include mutator methods for managing service state.
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */
public interface Service extends ServiceGetter {

    /**
     * Adds a new evaluation to the service.
     * @param eval - The evaluation object to add
     */
    void addEvaluation(Evaluation eval);
}