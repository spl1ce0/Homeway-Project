/**
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */

package homeway;

import java.io.Serializable;

/**
 * EvaluationClass
 * A concrete implementation of the Evaluation interface.
 * Represents a single review with a star rating and a text description.
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */
public class EvaluationClass implements Evaluation, Serializable {
    private int stars;
    private char[] description;

    /**
     * Constructor for EvaluationClass.
     * @param stars - The rating score (e.g., 1-5)
     * @param description - The text description of the review
     */
    public EvaluationClass(int stars, char[] description) {
        this.stars = stars;
        this.description = description;
    }

    @Override
    public int getStars() {
        return stars;
    }

    @Override
    public char[] getDescription() {
        return description;
    }
}