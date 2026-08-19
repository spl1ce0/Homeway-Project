package dataStructures;

import java.io.Serializable;

class RBNode<E> extends BTNode<E> implements Serializable {

    private boolean isRed;

    /**
     *
     * @param elem
     */
    public RBNode(E elem) {
        super(elem);
        isRed=true;
    }
    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(1)
     * @param element
     * @param parent
     * @param left
     * @param right
     */
    public RBNode( E element, RBNode<E> parent,
                   RBNode<E> left, RBNode<E> right ){
        super(element, parent,left, right);
        isRed=true;
    }

    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(1)
     * @param element
     * @param parent
     */
    public RBNode( E element, RBNode<E> parent){
        super(element, parent,null, null);
        isRed=true;
    }

    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(1)
     * @return isRed
     */
    public boolean isRed() { return isRed;}

    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(1)
     * @return isBlack
     */
    public boolean isBlack() { return !isRed;}

    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(1)
     */
    public void setRed() { isRed=true;}
    public void setBlack() { isRed=false;}

    /**
     * Update the left child and height
     * @param node
     */
    public void setLeftChild(RBNode<E> node) {
        //TODO: Left as an exercise.
        super.setLeftChild(node);
        RBNode<E> rightChild = (RBNode<E>) this.getRightChild();
        //to do
    }

    /**
     * Update the right child and height
     * @param node
     */
    public void setRightChild(RBNode<E> node) {
        //TODO: Left as an exercise.
        super.setRightChild(node);
        RBNode<E> leftChild = (RBNode<E>) this.getLeftChild();
        //to do
    }
    /**
     * returns the node that is further to the left
     * @return node
     */
    public RBNode<E> furtherLeftElement() {
        RBNode<E> node = this;
        while (node.getLeftChild()!=null){
            node = (RBNode<E>)(node.getLeftChild());
        }
        return node;
    }

    /**
     * returns the node that is further to the right
     * @return node
     */
    public RBNode<E> furtherRightElement() {
        RBNode<E> node = this;
        while (node.getRightChild()!=null){
            node = (RBNode<E>)(node.getRightChild());
        }
        return node;
    }
}
