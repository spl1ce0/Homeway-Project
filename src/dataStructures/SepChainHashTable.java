package dataStructures;


import java.io.*;
import java.util.HashMap;

/**
 * SepChain Hash Table
 * @author AED  Team
 * @version 1.0
 * @param <K> Generic Key
 * @param <V> Generic Value
 */
public class SepChainHashTable<K,V> extends HashTable<K,V> implements Serializable {

    //Load factors
    static final float IDEAL_LOAD_FACTOR =0.75f;
    static final float MAX_LOAD_FACTOR =0.9f;

    // The array of Map with singly linked list.
    private transient Map<K,V>[] table;

    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(N)
     * @param oos
     * @throws IOException
     */
    @Serial
    private void writeObject(ObjectOutputStream oos) throws IOException {
        oos.defaultWriteObject();
        oos.writeInt(table.length);

        for(int i=0;i<table.length;i++){
            if(table[i]!=null){
                Iterator<Entry<K,V>> it = table[i].iterator();
                while(it.hasNext()){
                    Map.Entry<K,V> entry = it.next();
                    oos.writeObject(entry.key());
                    oos.writeObject(entry.value());
                }
            }
        }
        oos.flush();
    }

    /**
     * Time Complexity: Best case -> O(N) and Worst Case -> O(N²)
     * @param ois
     * @throws IOException
     * @throws ClassNotFoundException
     */
    @Serial
    @SuppressWarnings("unchecked")
    private void readObject(ObjectInputStream ois) throws IOException, ClassNotFoundException {
        ois.defaultReadObject();
        int size = ois.readInt();
        this.table = new MapSinglyList[size];
        for(int i=0;i<size;i++){
            table[i] = new MapSinglyList<>();
        }
        int tableSize = this.currentSize;
        this.currentSize = 0;
        for (int i = 0; i < tableSize; i++) {
            K key =  (K) ois.readObject();
            V value = (V) ois.readObject();
            this.put(key, value);
        }
    }

    public SepChainHashTable(){
        this(DEFAULT_CAPACITY);
    }

    @SuppressWarnings("unchecked")
    public SepChainHashTable( int capacity ){
        //TODO: Left as exercise
        super(capacity);
        int arraySize = HashTable.nextPrime((int) (capacity/IDEAL_LOAD_FACTOR));
        table = (MapSinglyList<K,V>[]) new MapSinglyList[arraySize];
        for(int i=0;i<arraySize;i++){
            table[i] = new MapSinglyList<>();
        }
        maxSize = (int) (arraySize*MAX_LOAD_FACTOR);
    }

    // Returns the hash value of the specified key.
    protected int hash( K key ){
        return Math.abs( key.hashCode() ) % table.length;
    }
    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(N)
     * If there is an entry in the dictionary whose key is the specified key,
     * returns its value; otherwise, returns null.
     *
     * @param key whose associated value is to be returned
     * @return value of entry in the dictionary whose key is the specified key,
     * or null if the dictionary does not have an entry with that key
     */
    public V get(K key) {
        //TODO: Left as an exercise.
        if(isEmpty()) return null;
        Map<K,V> map = table[hash(key)];
        if(map == null) return null;
        return map.get(key);
    }

    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(N)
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
        if (isFull())
            rehash();
        //TODO: Left as an exercise.
        Map<K,V> map = table[hash(key)];
        if(map == null){
            map = new MapSinglyList<>();
            table[hash(key)] = map;
        }
        V oldValue = map.put(key, value);
        if (oldValue == null) currentSize++;
        return oldValue;
    }

    @SuppressWarnings("unchecked")
    private void rehash() {
        //TODO: Left as an exercise.
        if(isEmpty()) return;
        int oldCapacity = table.length;
        int newCapacity = nextPrime(oldCapacity * 2);
        Map<K,V>[] oldTable = table;
        table = (MapSinglyList<K,V>[]) new MapSinglyList[newCapacity];
        for(int i=0; i<newCapacity; i++){
            table[i] = new MapSinglyList<>();
        }
        super.maxSize = (int)(newCapacity * MAX_LOAD_FACTOR);
        super.currentSize = 0;
        for(int i = 0; i < oldCapacity; i++){
            if(oldTable[i] != null) {
                Iterator<Map.Entry<K,V>> it = oldTable[i].iterator();
                while(it.hasNext()){
                    Map.Entry<K,V> entry = it.next();
                    this.put(entry.key(), entry.value());
                }
            }
        }
    }

    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(N)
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
        V oldValue = table[hash(key)].remove(key);
        if (oldValue != null) currentSize--;
        return oldValue;
    }

    /**
     * Returns an iterator of the entries in the dictionary.
     *
     * @return iterator of the entries in the dictionary
     */
    public Iterator<Entry<K, V>> iterator() {
        return new SepChainHashTableIterator<>(table);
    }


}




