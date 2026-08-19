package dataStructures;

import dataStructures.exceptions.*;

/**
 * Stack in Array
 *
 * @author AED team
 * @version 1.0
 *
 * @param <E> Generic Element
 */
public class StackWithListInArray<E> implements Stack<E> {

    // Default capacity of the stack.
    static final int DEFAULT_CAPACITY = 1000;
    // Top of the empty stack.
    static final int EMPTY = -1;

    // Memory of the stack: a list in array.
    private List<E> array;
    // capacity
    private int capacity;
    @SuppressWarnings("unchecked")
    public StackWithListInArray( int capacity ) {
        array =  new ListInArray(capacity);
	this.capacity=capacity;
    }

    public StackWithListInArray( ) {
        this(DEFAULT_CAPACITY);
    }
    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(1)
     * Returns true iff the stack contains no
     * elements.
     *
     * @return true iff the stack contains no
     * elements, false otherwise
     */
    @Override
    public boolean isEmpty() {
	//TODO: Left as an exercise.
        return array.isEmpty();
    }

    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(1)
     * Returns the number of elements in the stack.
     *
     * @return number of elements in the stack
     */
    @Override
    public int size() {
        //TODO: Left as an exercise.
	return array.size();
    }

    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(1)
     * Returns the element at the top of the stack.
     * Requires
     *
     * @return element at top of stack
     * @throws EmptyStackException when size = 0
     */
    @Override
    public E top() {
       //TODO: Left as an exercise.
        if(isEmpty()){
            throw new EmptyStackException();
        }
        
        return array.getLast();
    }

    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(N) (if resize is needed)
     * Inserts the specified <code>element</code> onto
     * the top of the stack.
     *
     * @param element element to be inserted onto the stack
     * @throws FullStackException when size = capacity
     */
    @Override
    public void push(E element) {
        //TODO: Left as an exercise.
        if(array.size() == capacity){
            throw new FullStackException();
        }
        array.addLast(element);
    }

    
    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(1)
     * Removes and returns the element at the top of the
     * stack.
     *
     * @return element removed from top of stack
     * @throws EmptyStackException when size = 0
     */
    @Override
    public E pop() {
       //TODO: Left as an exercise.
        if(array.size() == 0){
            throw new EmptyStackException();
        }
        return array.removeLast();
    }
}