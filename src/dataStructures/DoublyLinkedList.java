/**
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */

package dataStructures;

import dataStructures.exceptions.InvalidPositionException;
import dataStructures.exceptions.NoSuchElementException;

import java.io.*;

/**
 * Doubly Linked List
 *
 * @author AED team
 * @version 1.0
 *
 * @param <E> Generic Element
 */
public class DoublyLinkedList<E> implements TwoWayList<E>, Serializable {
    /**
     *  Node at the head of the list.
     */
    private transient DoublyListNode<E> head;
    /**
     * Node at the tail of the list.
     */
    private transient DoublyListNode<E> tail;
    /**
     * Number of elements in the list.
     */
    private transient int currentSize;

    /**
     * Constructor of an empty double linked list.
     * head and tail are initialized as null.
     * currentSize is initialized as 0.
     */
    public DoublyLinkedList( ) {
        //TODO: Left as an exercise.

        head = null;
        tail = null;
        currentSize = 0;
    }

    /**
     * Time Complexity: Best case -> O(N) and Worst Case -> O(N)
     * @param oos
     * @throws IOException
     */
    @Serial
    private void writeObject(ObjectOutputStream oos) throws IOException {
        oos.defaultWriteObject();
        oos.writeInt(currentSize);
        DoublyListNode<E> current = head;
        while (current != null) {
            oos.writeObject(current.getElement());
            current = current.getNext();
        }
        oos.flush();
    }

    /**
     * Time Complexity: Best case -> O(N) and Worst Case -> O(N)
     * @param ois
     * @throws IOException
     * @throws ClassNotFoundException
     */
    @Serial
    @SuppressWarnings("unchecked")
    private void readObject(ObjectInputStream ois) throws IOException, ClassNotFoundException {
        ois.defaultReadObject();
        int size = ois.readInt();
        for (int i = 0; i < size; i++) {

            E element = (E) ois.readObject();
            addLast(element);
        }
    }

    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(1)
     * Returns true iff the list contains no elements.
     * @return true if list is empty
     */
    public boolean isEmpty() {
        //TODO: Left as an exercise.

        if (currentSize != 0) return false;
        return true;
    }

    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(1)
     * Returns the number of elements in the list.
     * @return number of elements in the list
     */

    public int size() {
        //TODO: Left as an exercise.

        return currentSize;
    }

    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(1)
     * Returns a two-way iterator of the elements in the list.
     *
     * @return Two-Way Iterator of the elements in the list
     */

    public TwoWayIterator<E> twoWayiterator() {
        return new TwoWayDoublyIterator<>(head, tail);
    }
    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(1)
     * Returns an iterator of the elements in the list (in proper sequence).
     * @return Iterator of the elements in the list
     */
    public Iterator<E> iterator() {
        return new DoublyIterator<>(head);
    }

    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(1)
     * Inserts the element at the first position in the list.
     * @param element - Element to be inserted
     */
    public void addFirst( E element ) {
        //TODO: Left as an exercise.

        DoublyListNode<E> newNode = new DoublyListNode<E>(element);
        if (currentSize != 0) {
            head.setPrevious(newNode);
            newNode.setNext(head);
            head = newNode;
        }
        else {
            head = newNode;
            tail = newNode;
        }
        currentSize++;
    }

    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(1)
     * Inserts the element at the last position in the list.
     * @param element - Element to be inserted
     */
    public void addLast( E element ) {
        //TODO: Left as an exercise.

        DoublyListNode<E> newNode = new DoublyListNode<E>(element);
        if (!isEmpty()) {
            tail.setNext(newNode);
            newNode.setPrevious(tail);
            tail = newNode;
        } else {
            head = newNode;
            tail = newNode;
        }
        currentSize++;
    }

    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(1)
     * Returns the first element of the list.
     * @return first element in the list
     * @throws NoSuchElementException - if size() == 0
     */
    public E getFirst( ) {
        //TODO: Left as an exercise.

        if (currentSize == 0) throw new NoSuchElementException();
        return head.getElement();
    }

    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(1)
     * Returns the last element of the list.
     * @return last element in the list
     * @throws NoSuchElementException - if size() == 0
     */
    public E getLast( ) {
        //TODO: Left as an exercise.
        
        if (currentSize == 0) throw new NoSuchElementException();
        return tail.getElement();
    }


    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(N)
     * Returns the element at the specified position in the list.
     * Range of valid positions: 0, ..., size()-1.
     * If the specified position is 0, get corresponds to getFirst.
     * If the specified position is size()-1, get corresponds to getLast.
     * @param position - position of element to be returned
     * @return element at position
     * @throws InvalidPositionException if position is not valid in the list
     */
    public E get( int position ) {
        //TODO: Left as an exercise.
        
        if (position < 0 || position >= currentSize) throw new InvalidPositionException();

        int index = 0;
        DoublyListNode<E> currentNode = head;

        while (index < position) { // this while loop iterates through each node until the desired one
            currentNode = currentNode.getNext();
            index++;
        }
        return currentNode.getElement();   
    }

    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(N)
     * Returns the position of the first occurrence of the specified element
     * in the list, if the list contains the element.
     * Otherwise, returns -1.
     * @param element - element to be searched in list
     * @return position of the first occurrence of the element in the list (or -1)
     */
    public int indexOf( E element ) {
        //TODO: Left as an exercise.
        
        int index = 0;
        DoublyListNode<E> currentNode = head;

        while (index < currentSize) {
            if (currentNode.getElement().equals(element)) return index;
            currentNode = currentNode.getNext();
            index++;
        }
        return -1;
    }

    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(N)
     * Inserts the specified element at the specified position in the list.
     * Range of valid positions: 0, ..., size().
     * If the specified position is 0, add corresponds to addFirst.
     * If the specified position is size(), add corresponds to addLast.
     * @param position - position where to insert element
     * @param element - element to be inserted
     * @throws InvalidPositionException - if position is not valid in the list
     */
    public void add( int position, E element ) {
        //TODO: Left as an exercise.

        if (position < 0 || position > currentSize) throw new InvalidPositionException();

        if (position == 0) {
            addFirst(element);
            return;
        }
        if (position == currentSize) {
            addLast(element);
            return;
        }

        int index = 0;

        DoublyListNode<E> currentNode = head;
        while (index < position) {
            currentNode = currentNode.getNext();
            index++;
        }
        DoublyListNode<E> newNode = new DoublyListNode<E>(element, currentNode.getPrevious(), currentNode);
        currentNode.getPrevious().setNext(newNode);
        currentNode.setPrevious(newNode);
        currentSize++;
    }

    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(1)
     * Removes and returns the element at the first position in the list.
     * @return element removed from the first position of the list
     * @throws NoSuchElementException - if size() == 0
     */
    public E removeFirst( ) {
        //TODO: Left as an exercise.
        
        if (currentSize == 0) throw new NoSuchElementException();
        
        E element = head.getElement();

        if (currentSize == 1) {
            head = null;
            tail = null;
        }
        else {
            head = head.getNext();
            head.setPrevious(null); 
        }
        currentSize--;
        return element;
    }

    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(1)
     * Removes and returns the element at the last position in the list.
     * @return element removed from the last position of the list
     * @throws NoSuchElementException - if size() == 0
     */
    public E removeLast( ) {
        //TODO: Left as an exercise.
  
        if (currentSize == 0) throw new NoSuchElementException();
        
        E element = tail.getElement();
        
        if (currentSize == 1) {
            head = null;
            tail = null;
        }
        else {
            tail = tail.getPrevious();
            tail.setNext(null); 
        }
        currentSize--;
        return element;
    }

    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(N)
     *  Removes and returns the element at the specified position in the list.
     * Range of valid positions: 0, ..., size()-1.
     * If the specified position is 0, remove corresponds to removeFirst.
     * If the specified position is size()-1, remove corresponds to removeLast.
     * @param position - position of element to be removed
     * @return element removed at position
     * @throws InvalidPositionException - if position is not valid in the list
     */
    public E remove( int position ) {
        //TODO: Left as an exercise.

        if (position < 0 || position >= currentSize) throw new InvalidPositionException();
        if (position == 0) return removeFirst();
        if (position == currentSize-1) return removeLast();

        int index = 0;
        DoublyListNode<E> currentNode = head;
        while (index < position) {
            currentNode = currentNode.getNext();
            index++;
        }
        E element = currentNode.getElement();
        DoublyListNode<E> previous = currentNode.getPrevious();
        DoublyListNode<E> next = currentNode.getNext();
        next.setPrevious(previous);
        previous.setNext(next);

        currentSize--;
        return element;
    }

}
