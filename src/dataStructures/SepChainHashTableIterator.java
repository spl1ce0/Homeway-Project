package dataStructures;
/**
 * SepChain Hash Table Iterator
 * @author AED  Team
 * @version 1.0
 * @param <K> Generic Key
 * @param <V> Generic Value
 */
import dataStructures.exceptions.NoSuchElementException;

class SepChainHashTableIterator<K,V> implements Iterator<Map.Entry<K,V>> {

    //TODO: Left as exercise
    private int index;
    private Map.Entry<K,V> nextToReturn;
    private Iterator<Map.Entry<K,V>> iterator;

    private Map<K,V>[] table;

    public SepChainHashTableIterator(Map<K,V>[] table) {
        //TODO: Left as exercise
        this.table = table;
        index = 0;
        iterator = null;
        nextToReturn = null;

        findNext();
    }

    /**
     * Returns true if next would return an element
     * rather than throwing an exception.
     *
     * @return true iff the iteration has more elements
     */
    public boolean hasNext() {
	//TODO: Left as exercise
        return nextToReturn != null;
    }

    /**
     * Returns the next element in the iteration.
     *
     * @return the next element in the iteration
     * @throws NoSuchElementException - if call is made without verifying pre-condition
     */
    public Map.Entry<K,V> next() throws NoSuchElementException {
        //TODO: Left as exercise
        if(!hasNext()){
            throw new NoSuchElementException();
        }
        Map.Entry<K,V> entry = nextToReturn;
        findNext();
        return entry;
    }

    private void findNext(){
        if(iterator != null &&  iterator.hasNext()){
            nextToReturn = iterator.next();
            return;
        }
        while(index < table.length){
            Map<K,V> bucket = table[index];
            index++;
            if(bucket != null && !bucket.isEmpty()){
                iterator = bucket.iterator();
                if(iterator.hasNext()){
                    nextToReturn = iterator.next();
                    return;
                }
            }
        }
        nextToReturn = null;
    }

    /**
     * Restarts the iteration.
     * After rewind, if the iteration is not empty, next will return the first element.
     */
    public void rewind() {
        //TODO: Left as exercise
        index = 0;
        iterator = null;
        nextToReturn = null;
        findNext();
    }
}

