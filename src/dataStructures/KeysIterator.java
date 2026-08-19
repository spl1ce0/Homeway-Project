package dataStructures;

import dataStructures.exceptions.NoSuchElementException;
/**
 * Iterator of keys
 * @author AED  Team
 * @version 1.0
 * @param <E> Generic element
 */
class KeysIterator<E> implements Iterator<E> {

    
     //TODO: Left as an exercise.

     private final Iterator<Map.Entry<E,?>> keyIterator;

    public KeysIterator(Iterator<Map.Entry<E,?>> it) {
       //TODO: Left as an exercise.
        keyIterator = it;
    }

    /**
     * Returns true if next would return an element
     * rather than throwing an exception.
     *
     * @return true iff the iteration has more elements
     */
    public boolean hasNext() {
	//TODO: Left as an exercise.
        return keyIterator.hasNext();
    }

    /**
     * Returns the next element in the iteration.
     *
     * @return the next element in the iteration
     * @throws NoSuchElementException - if call is made without verifying pre-condition
     */
    public E next() throws NoSuchElementException {
	//TODO: Left as an exercise.
        if (!hasNext()) throw new NoSuchElementException();
        return keyIterator.next().key();
    }

    /**
     * Restarts the iteration.
     * After rewind, if the iteration is not empty, next will return the first element.
     */
    public void rewind() {
        //TODO: Left as an exercise.
        keyIterator.rewind();
    }
}
