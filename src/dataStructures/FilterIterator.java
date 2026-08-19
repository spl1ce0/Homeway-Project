/**
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */

package dataStructures;

import dataStructures.exceptions.NoSuchElementException;

/**
 * Iterator Abstract Data Type with Filter
 * Includes description of general methods for one way iterator.
 * @author AED  Team
 * @version 1.0
 * @param <E> Generic Element
 *
 */
public class FilterIterator<E> implements Iterator<E> {

    /**
     *  Iterator of elements to filter.
     */
    private final Iterator<E> iterator;

    /**
     *  Filter.
     */
    private final Predicate<E> filter;

    /**
     * Node with the next element in the iteration.
     */
    private E nextToReturn;

    /**
     *
     * @param list to be iterated
     * @param filter
     */
    public FilterIterator(Iterator<E> list, Predicate<E> filter) {
        //TODO: Left as an exercise.
        this.iterator = list;
        this.filter = filter;
        this.nextToReturn = findNext();
    }

    /**
     * Returns true if next would return an element
     *
     * @return true iff the iteration has more elements
     */
    public boolean hasNext() {
        //TODO: Left as an exercise.
        return nextToReturn !=null;
    }

    /**
     * Returns the next element in the iteration.
     *
     * @return the next element in the iteration
     * @throws NoSuchElementException - if call is made without verifying pre-condition
     */
    public E next() {
        //TODO: Left as an exercise.
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        E toReturn = nextToReturn;
        nextToReturn = findNext();
        return toReturn;
    }
    private E findNext() {
        while (iterator.hasNext()) {
            E elem = iterator.next();
            if (filter.check(elem)) {
                return elem;
            }
        }
        return null;
    }
    /**
     * Restarts the iteration.
     * After rewind, if the iteration is not empty, next will return the first element.
     */
    public void rewind() {
        //TODO: Left as an exercise.
        iterator.rewind();
        nextToReturn = null;
        while (iterator.hasNext()) {
            E elem = iterator.next();
            if (filter.check(elem)) {
                nextToReturn = elem;
                return;
            }
        }
    }

}
