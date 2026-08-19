package homeway;

/**
 * Evaluation Interface
 * Represents a user review for a service, containing a rating score and a text description.
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */
public interface Evaluation {

    /**
     * Returns the rating score given in this evaluation.
     * @return The number of stars (1 to 5)
     */
    int getStars();

    /**
     * Returns the text description or comment associated with this evaluation.
     * @return A character array containing the description
     */
    char[] getDescription();
}
