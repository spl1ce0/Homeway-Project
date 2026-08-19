package homeway;

import dataStructures.TwoWayList;

/**
 * ServiceGetter Interface
 * Defines the read-only public interface for accessing service information.
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */
public interface ServiceGetter {

    /**
     * Returns the type of the service (LODGING, EATING, LEISURE).
     * @return The ServiceType enum value
     */
    ServiceType getType();

    /**
     * Returns the unique name of the service.
     * @return The name of the service
     */
    String getName();

    /**
     * Returns the geographic location of the service.
     * @return An array containing [latitude, longitude]
     */
    long[] getLoc();

    /**
     * Returns the base price of the service.
     * @return The price as an integer
     */
    int getPrice();

    /**
     * Returns the effective price of the service, potentially accounting for discounts or dynamic pricing.
     * @return The effective price as a double
     */
    double getEffectivePrice();

    /**
     * Returns the average evaluation score (stars) of the service.
     * @return The average rating rounded to the nearest integer
     */
    int getAverageEval();

    /**
     * Checks if any evaluation description for this service contains the specified tag.
     * @param tag - The character array of the tag to search for
     * @return true if the tag is found, false otherwise
     */
    boolean findTag(char[] tag);

    /**
     * Returns the list of all evaluations received by this service.
     * @return A TwoWayList containing Evaluation objects
     */
    TwoWayList<Evaluation> getEvaluations();
}