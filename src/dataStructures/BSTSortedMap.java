package dataStructures;

import dataStructures.exceptions.EmptyMapException;
/**
 * Binary Search Tree Sorted Map
 * @author AED  Team
 * @version 1.0
 * @param <K> Generic Key
 * @param <V> Generic Value
 */
public class BSTSortedMap<K extends Comparable<K>,V> extends BTree<Map.Entry<K,V>> implements SortedMap<K,V>{

    /**
     * Constructor
     */
    public BSTSortedMap(){
        super();
    }
    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(N)
     * Returns the entry with the smallest key in the dictionary.
     *
     * @return
     * @throws EmptyMapException
     */
    @Override
    public Entry<K, V> minEntry() {
        if (isEmpty())
            throw new EmptyMapException();
        return furtherLeftElement().getElement();
    }

    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(N)
     * Returns the entry with the largest key in the dictionary.
     *
     * @return
     * @throws EmptyMapException
     */
    @Override
    public Entry<K, V> maxEntry() {
        if (isEmpty())
            throw new EmptyMapException();
        return furtherRightElement().getElement();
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
    @Override
    public V get(K key) {
        Node<Entry<K,V>> node=getNode((BTNode<Entry<K,V>>)root,key);
        if (node!=null)
            return node.getElement().value();
        return null;
    }

    protected BTNode<Entry<K,V>> getNode(BTNode<Entry<K,V>> node, K key) {
        //TODO: Left as an exercise.
        BTNode<Entry<K,V>> current = node;
        BTNode<Entry<K,V>> parent = null;
        while (current!=null){
            parent = current;
            int compare = key.compareTo(current.getElement().key());
            if (compare==0) return current;
            else if (compare>0) current = (BTNode<Entry<K, V>>) current.getRightChild();
            else current = (BTNode<Entry<K, V>>) current.getLeftChild();
        }
        return parent;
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
    @Override
    public V put(K key, V value) {
        //TODO: Left as an exercise.
        Entry<K, V> entry = new Entry<>(key, value);
        if(root==null) {
            root = new BTNode<>(entry);
            currentSize++;
            return null;
        }
        BTNode<Entry<K,V>> node = (BTNode<Entry<K,V>>) root;
        BTNode<Entry<K,V>> parent = null;
        while(node!=null){
            parent = node;
            int compare = key.compareTo(node.getElement().key());
            if (compare==0) {
                V oldValue = node.getElement().value();
                node.setElement(entry);
                return oldValue;
            } else if(compare>0) node = (BTNode<Entry<K,V>>) node.getRightChild();
            else node = (BTNode<Entry<K,V>>) node.getLeftChild();

        }
        BTNode<Entry<K,V>> newNode = new BTNode<>(entry, parent);
        if (key.compareTo(parent.getElement().key()) < 0) {
            parent.setLeftChild(newNode);
        } else  {
            parent.setRightChild(newNode);
        }
        currentSize++;
        return null;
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
    @Override
    public V remove(K key) {
        //TODO: Left as an exercise.
        BTNode<Entry<K,V>> node = getNode((BTNode<Entry<K,V>>)(root),key);

        if (node!=null) {
            V oldValue = node.getElement().value();
            BTNode<Entry<K,V>> leftChild = (BTNode<Entry<K,V>>)(node.getLeftChild());
            BTNode<Entry<K,V>> rightChild = (BTNode<Entry<K,V>>)(node.getRightChild());
            if (node == root) {
                if(node.isLeaf()) root=null;
                else if(node.getLeftChild() != null && node.getRightChild() == null){
                    leftChild.setParent(null);
                    root = leftChild;
                } else if(node.getLeftChild() == null && node.getRightChild() != null){
                    rightChild.setParent(null);
                    root = rightChild;
                } else {
                    removeCase3(node);
                }
            } else {
                BTNode<Entry<K,V>> parent = (BTNode<Entry<K,V>>)(node.getParent());
                if(parent.getLeftChild() == node){
                    if(node.isLeaf()){
                        parent.setLeftChild(null);
                    } else if(node.getLeftChild() != null && node.getRightChild() == null){
                        parent.setLeftChild(node.getLeftChild());
                        leftChild.setParent(parent);
                    } else if(node.getLeftChild() == null && node.getRightChild() != null){
                        parent.setLeftChild(node.getRightChild());
                        rightChild.setParent(parent);
                    } else {
                        removeCase3(node);
                    }
                } else if(parent.getRightChild() == node) {
                    if (node.isLeaf()) {
                        parent.setRightChild(null);
                    } else if (node.getLeftChild() != null && node.getRightChild() == null) {
                        parent.setRightChild(node.getLeftChild());
                        leftChild.setParent(parent);
                    } else if (node.getLeftChild() == null && node.getRightChild() != null) {
                        parent.setRightChild(node.getRightChild());
                        rightChild.setParent(parent);
                    } else {
                        removeCase3(node);
                    }
                }
            }
            currentSize--;
            return oldValue;
        }
        return null;
    }

    private void removeCase3(BTNode<Entry<K,V>> node){
        BTNode<Entry<K,V>> leftChild = (BTNode<Entry<K,V>>)(node.getLeftChild());
        BTNode<Entry<K,V>> movedNode = leftChild.furtherRightElement();
        node.setElement(movedNode.getElement());
        BTNode<Entry<K,V>> movedNodeParent = (BTNode<Entry<K,V>>)movedNode.getParent();
        BTNode<Entry<K,V>> movedNodeChild = (BTNode<Entry<K,V>>)movedNode.getLeftChild();

        if(movedNodeParent == node){
            movedNodeParent.setLeftChild(movedNodeChild);
        } else {
            movedNodeParent.setRightChild(movedNodeChild);
        }
        if(movedNodeChild != null){
            movedNodeChild.setParent(movedNodeParent);
        }
    }

    /**
     * Returns an iterator of the entries in the dictionary.
     *
     * @return iterator of the entries in the dictionary
     */
    @Override
    public Iterator<Entry<K, V>> iterator() {
        return new InOrderIterator<>((BTNode<Entry<K,V>>) root);
    }

    /**
     * Returns an iterator of the values in the dictionary.
     *
     * @return iterator of the values in the dictionary
     */
    @Override
@SuppressWarnings({"unchecked","rawtypes"})
    public Iterator<V> values() {
        return new ValuesIterator(iterator());
    }

    /**
     * Returns an iterator of the keys in the dictionary.
     *
     * @return iterator of the keys in the dictionary
     */
    @Override
@SuppressWarnings({"unchecked","rawtypes"})
    public Iterator<K> keys() {
        return new KeysIterator(iterator());
    }
}
