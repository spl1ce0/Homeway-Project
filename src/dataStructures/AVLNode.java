package dataStructures;

import java.io.Serializable;

/**
 * AVL Tree Node
 * @author AED  Team
 * @version 1.0
 * @param <E> Generic Element
 */
class AVLNode<E> extends BTNode<E> {
    // Height of the node
    protected int height;

    public AVLNode(E elem) {
        super(elem);
        height=0;
    }

    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(1)
     * @param element
     * @param parent
     * @param left
     * @param right
     */
    public AVLNode( E element, AVLNode<E> parent,
                    AVLNode<E> left, AVLNode<E> right ){
        //TODO: Left as an exercise.
        super(element,parent,left,right);
        height= Math.max(height(left),height(right)) + 1;
    }

    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(1)
     * @param element
     * @param parent
     */
    public AVLNode( E element, AVLNode<E> parent){
        super(element, parent,null, null);
        height= 0;
    }

    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(1)
     * @param node
     * @return height
     */
    private int height(AVLNode<E> node) {
        if (node==null)	return -1;
        return node.getHeight();
    }

    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(1)
     * @return height
     */
    public int getHeight() {
        return height;
    }

    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(1)
     * Update the left child and height
     * @param node
     */
    public void setLeftChild(AVLNode<E> node) {
        //TODO: Left as an exercise.
        super.setLeftChild(node);
        AVLNode<E> rightChild = (AVLNode<E>) this.getRightChild();
        height = Math.max(height(node), height(rightChild)) + 1;
    }

    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(1)
     * Update the right child and height
     * @param node
     */
    public void setRightChild(AVLNode<E> node) {
        //TODO: Left as an exercise.
        super.setRightChild(node);
        AVLNode<E> leftChild = (AVLNode<E>) this.getLeftChild();
        height = Math.max(height(node), height(leftChild)) + 1;
    }
// others public methods
//TODO: Left as an exercise.
    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(h)
     * returns the node that is further to the left
     * @return node
     */
    public AVLNode<E> furtherLeftElement() {
        //TODO: Left as an exercise.
        AVLNode<E> node = this;
        while (node.getLeftChild()!=null){
            node = (AVLNode<E>)(node.getLeftChild());
        }
        return node;
    }

    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(h)
     * returns the node that is further to the right
     * @return node
     */
    public AVLNode<E> furtherRightElement() {
        //TODO: Left as an exercise.
        AVLNode<E> node = this;
        while (node.getRightChild()!=null){
            node = (AVLNode<E>)(node.getRightChild());
        }
        return node;
    }

}
