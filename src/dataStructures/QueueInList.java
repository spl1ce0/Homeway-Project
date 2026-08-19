package dataStructures;

import dataStructures.exceptions.*;

public class QueueInList<E> implements Queue<E> {

    // Memory of the queue: a list.
    private List<E> list;

    public QueueInList( ){
        list = new SinglyLinkedList<E>();
    }

    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(1)
     * Returns true iff the queue contains no elements.
     *
     * @return
     */
    @Override
    public boolean isEmpty() {
        //TODO: Left as an exercise.
        return list.isEmpty();
    }

    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(1)
     * Returns the number of elements in the queue.
     *
     * @return
     */
    @Override
    public int size() {
        //TODO: Left as an exercise.
        return list.size();
    }

    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(1)
     * Inserts the specified element at the rear of the queue.
     *
     * @param element
     */
    @Override
    public void enqueue(E element) {
        //TODO: Left as an exercise.
        list.addLast(element);
    }

    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(1)
     * Removes and returns the element at the front of the queue.
     *
     * @return
     * @throws EmptyQueueException
     */
    @Override
    public E dequeue() {
        //TODO: Left as an exercise.
        if(list.isEmpty()){
            throw new EmptyQueueException();
        }
        return list.removeFirst();
    }
    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(1)
     * Returns the element at the front of the queue.
     *
     * @return
     * @throws EmptyQueueException
     */
    @Override
    public E peek() throws EmptyQueueException {
        //TODO: Left as an exercise.
        if(list.isEmpty()){
            throw new EmptyQueueException();
        }
        return list.getFirst();
    }
}