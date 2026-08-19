package dataStructures;
/**
 * Map with a singly linked list with head and size
 * @author AED  Team
 * @version 1.0
 * @param <K> Generic Key
 * @param <V> Generic Value
 */
class MapSinglyList<K,V> implements Map<K, V> {


    private SinglyListNode<Entry<K,V>> head;


    public MapSinglyList() {
        //TODO: Left as exercise
        head = null;
    }

    /**
     * Returns true iff the dictionary contains no entries.
     *
     * @return true if dictionary is empty
     */
  
    public boolean isEmpty() {
	//TODO: Left as exercise
        return head == null;
    }

    /**
     * Returns the number of entries in the dictionary.
     *
     * @return number of elements in the dictionary
     */
    @Override
    public int size() {
	//TODO: Left as exercise
        SinglyListNode<Entry<K,V>> current = head;
        int count = 0;
        while(current != null){
            current = current.getNext();
            count++;
        }
        return count;
    }

    /**
     * If there is an entry in the dictionary whose key is the specified key,
     * returns its value; otherwise, returns null.
     *
     * @param key whose associated value is to be returned
     * @return value of entry in the dictionary whose key is the specified key,
     * or null if the dictionary does not have an entry with that key
     */
    @Override
    public V get(K key) {
        //TODO: Left as exercise
        SinglyListNode<Entry<K,V>> current = head;
        while(current != null){
            if(current.getElement().key().equals(key)){
                return current.getElement().value();
            }
            current = current.getNext();
        }
        return null;
    }
    

    /**
     * If there is an entry in the dictionary whose key is the specified key,
     * replaces its value by the specified value and returns the old value;
     * otherwise, inserts the entry (key, value) and returns null.
     *
     * @param key   with which the specified value is to be associated
     * @param value to be associated with the specified key
     * @return previous value associated with key,
     * or null if the dictionary does not have an entry with that key
     */
    
    public V put(K key, V value) {
        //TODO: Left as an exercise.
        if(head == null){
            head = new SinglyListNode<Entry<K,V>>(new Entry<K,V>(key,value));
            return null;
        }
        V oldValue = null;
        SinglyListNode<Entry<K,V>> current = head;
        SinglyListNode<Entry<K,V>> tail = current;
        while(current != null){
            if(current.getElement().key().equals(key)){
                oldValue = current.getElement().value();
                current.setElement(new Entry<K,V>(key,value));
                return oldValue;
            }
            tail = current;
            current = current.getNext();
        }
        tail.setNext(new SinglyListNode<Entry<K,V>>(new Entry<K,V>(key,value)));
        return null;
    }

    /**
     * If there is an entry in the dictionary whose key is the specified key,
     * removes it from the dictionary and returns its value;
     * otherwise, returns null.
     *
     * @param key whose entry is to be removed from the map
     * @return previous value associated with key,
     * or null if the dictionary does not an entry with that key
     */
    public V remove(K key) {
        //TODO: Left as an exercise.
        if(head == null){
            return null;
        }
        if(head.getElement().key().equals(key)){
            V oldValue = head.getElement().value();
            head = head.getNext();
            return oldValue;
        }
        SinglyListNode<Entry<K,V>> current = head.getNext();
        SinglyListNode<Entry<K,V>> previous = head;
        while(current != null){
            if(current.getElement().key().equals(key)){
                V oldValue = current.getElement().value();
                previous.setNext(current.getNext());
                return oldValue;
            }
            previous = current;
            current = current.getNext();
        }
        return null;
    }

    /**
     * Returns an iterator of the entries in the dictionary.
     *
     * @return iterator of the entries in the dictionary
     */
    public Iterator<Entry<K, V>> iterator() {
        return new SinglyIterator<>(head);
    }

    /**
     * Returns an iterator of the values in the dictionary.
     *
     * @return iterator of the values in the dictionary
     */
    @SuppressWarnings({"unchecked","rawtypes"})
    public Iterator<V> values() {
        return new ValuesIterator(iterator());
    }

    /**
     * Returns an iterator of the keys in the dictionary.
     *
     * @return iterator of the keys in the dictionary
     */
    @SuppressWarnings({"unchecked","rawtypes"})
    public Iterator<K> keys() {
        return new KeysIterator(iterator());
    }

}
