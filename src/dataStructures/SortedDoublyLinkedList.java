/**
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */

package dataStructures;

import dataStructures.exceptions.*;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serial;

/**
 * Sorted Doubly linked list Implementation
 * @author AED  Team
 * @version 1.0
 * @param <E> Generic Element
 *
 */
public class SortedDoublyLinkedList<E> implements SortedList<E> {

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
     * Comparator of elements.
     */
    private final Comparator<E> comparator;
    /**
     * Constructor of an empty sorted double linked list.
     * head and tail are initialized as null.
     * currentSize is initialized as 0.
     */
    public SortedDoublyLinkedList(Comparator<E> comparator) {
        //TODO: Left as an exercise.
        this.comparator = comparator;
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
            add(element);
        }
    }


    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(1)
     * Returns true iff the list contains no elements.
     * @return true if list is empty
     */
    public boolean isEmpty() {
        return currentSize==0;
    }

    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(1)
     * Returns the number of elements in the list.
     * @return number of elements in the list
     */

    public int size() {
        return currentSize;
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
     * Returns the first element of the list.
     * @return first element in the list
     * @throws NoSuchElementException - if size() == 0
     */
    public E getMin( ) {
        //TODO: Left as an exercise.
        return head.getElement();
    }

    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(1)
     * Returns the last element of the list.
     * @return last element in the list
     * @throws NoSuchElementException - if size() == 0
     */
    public E getMax( ) {
        //TODO: Left as an exercise.
        return tail.getElement();
    }
    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(N)
     * Returns the first occurrence of the element equals to the given element in the list.
     * @return element in the list or null
     */
    public E get(E element) {
        //TODO: Left as an exercise.
        DoublyListNode<E> current = head;

        while(current != null) {
            if (current.getElement().equals(element)) {
                return current.getElement();
            }
            current = current.getNext();
        }
        return null;
    }

    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(N)
     * Returns true iff the element exists in the list.
     *
     * @param element to be found
     * @return true iff the element exists in the list.
     */
    public boolean contains(E element) {
        //TODO: Left as an exercise.
        return get(element) != null;
    }

    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(N)
     * Inserts the specified element at the list, according to the natural order.
     * If there is an equal element, the new element is inserted after it.
     * @param element to be inserted
     */
    public void add(E element) {
        //TODO: Left as an exercise.
        DoublyListNode<E> newNode = new DoublyListNode<>(element);

        if (isEmpty()) {
            head = tail = newNode;
            currentSize++;
            return;
        }


        if (comparator.compare(element, head.getElement()) < 0) {
            newNode.setNext(head);
            head.setPrevious(newNode);
            head = newNode;
            currentSize++;
            return;
        }
        if(comparator.compare(element, tail.getElement()) > 0) {
            newNode.setPrevious(tail);
            tail.setNext(newNode);
            tail = newNode;
            currentSize++;
            return;
        }

        DoublyListNode<E> current = head;
        while (current.getNext() != null && comparator.compare(current.getNext().getElement(), element) <= 0) {
            current = current.getNext();
        }

        if (current.getNext() == null) {
            current.setNext(newNode);
            newNode.setPrevious(current);
            tail = newNode;
        } else {
            newNode.setNext(current.getNext());
            newNode.setPrevious(current);
            current.getNext().setPrevious(newNode);
            current.setNext(newNode);
        }

        currentSize++;
    }

    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(N)
     * Removes and returns the first occurrence of the element equals to the given element in the list.
     * @return element removed from the list or null if !belongs(element)
     */
    public E remove(E element) {
        //TODO: Left as an exercise.

        if (isEmpty() || !contains(element)) {
            return null;
        }
        int i = 0;
        DoublyListNode<E> current = head;
        while(i < currentSize){
            if(element.equals(current.getElement())) {
                if(current.equals(head)){
                    head = head.getNext();
                    if(head != null){
                        head.setPrevious(null);
                    }
                } else current.getPrevious().setNext(current.getNext());

                if(current.equals(tail)){
                    tail = current.getPrevious();
                    if(tail != null){
                        tail.setNext(null);
                    }
                } else {
                    current.getNext().setPrevious(current.getPrevious());
                }
                currentSize--;
                return current.getElement();
            }
            current = current.getNext();
            i++;
        }
        return null;
    }
}
