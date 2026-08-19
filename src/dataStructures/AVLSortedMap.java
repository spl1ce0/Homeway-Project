package dataStructures;

import java.io.Serializable;

/**
 * AVL Tree Sorted Map
 * @author AED  Team
 * @version 1.0
 * @param <K> Generic Key
 * @param <V> Generic Value
 */
public class AVLSortedMap <K extends Comparable<K>,V> extends AdvancedBSTree<K,V> {
    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(log(N))
     * @param key
     * @param value
     * @return
     */
    public V put(K key, V value) {

        //TODO: Left as an exercise.
        // If exists a entry with this Key, update the node with new element
        // and return the old value of the entry
        // otherwise, insert the newNode, "rebalance" from the insertion position
        // and return value

        Entry<K, V> entry = new Entry<>(key, value);
        if(root==null) {
            root = new AVLNode<>(entry);
            currentSize++;
            return null;
        }
        AVLNode<Entry<K,V>> node = (AVLNode<Entry<K,V>>)getNode((BTNode<Entry<K,V>>)(root),key);
        if(node.getElement().key().equals(key)) {
            V oldValue = node.getElement().value();
            node.setElement(entry);
            return oldValue;
        }
        AVLNode<Entry<K,V>> parent = node;
        AVLNode<Entry<K,V>> newNode = new AVLNode<>(entry, parent);
        if (key.compareTo(parent.getElement().key()) < 0) {
            parent.setLeftChild(newNode);
        } else  {
            parent.setRightChild(newNode);
        }
        currentSize++;
        rebalance(newNode);
        return null;
    }
    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(log(N))
     * @param node
     */
    private void rebalance(AVLNode<Entry<K,V>> node) {
        AVLNode<Entry<K,V>> current = node;
        AVLNode<Entry<K,V>> y;
        AVLNode<Entry<K,V>> x;
        while (current != null){
            int leftHeight = height((AVLNode<Entry<K,V>>) current.getLeftChild());
            int rightHeight = height((AVLNode<Entry<K,V>>) current.getRightChild());
            current.height = 1 + Math.max(leftHeight, rightHeight);
            if(isUnbalanced(current)){
                y = taller(current);
                x = taller(y);
                current = (AVLNode<Entry<K,V>>) restructure(x);
                if(current.getLeftChild()!=null) changeHeight((AVLNode<Entry<K,V>>) current.getLeftChild());
                if(current.getRightChild()!=null) changeHeight((AVLNode<Entry<K,V>>) current.getRightChild());
                changeHeight(current);
            }
            current = (AVLNode<Entry<K,V>>) current.getParent();
        }
    }
    private void changeHeight(AVLNode<Entry<K,V>> node){
        if(node==null) return;
        int left = height((AVLNode<Entry<K,V>>) node.getLeftChild());
        int right = height((AVLNode<Entry<K,V>>) node.getRightChild());
        node.height = 1 + Math.max(left, right);
    }
    private AVLNode<Entry<K,V>> taller(AVLNode<Entry<K,V>> node){
        int leftHeight = height((AVLNode<Entry<K,V>>) node.getLeftChild());
        int rightHeight = height((AVLNode<Entry<K,V>>) node.getRightChild());
        if(leftHeight==rightHeight){
            if(node == root) return (AVLNode<Entry<K,V>>) node.getLeftChild();
            AVLNode<Entry<K,V>> nodeParent = (AVLNode<Entry<K,V>>) node.getParent();
            if(node == nodeParent.getLeftChild()) return (AVLNode<Entry<K,V>>) node.getLeftChild();
            else return (AVLNode<Entry<K,V>>) node.getRightChild();
        }
        if(leftHeight>rightHeight) return (AVLNode<Entry<K,V>>) node.getLeftChild();
        else return (AVLNode<Entry<K,V>>) node.getRightChild();
    }

    private int height(AVLNode<Entry<K,V>> node){
        if(node != null){
            return node.getHeight();
        }
        return -1;
    }
    private boolean isUnbalanced(AVLNode<Entry<K,V>> node) {
        int leftHeight = height((AVLNode<Entry<K,V>>)(node.getLeftChild()));
        int rightHeight = height((AVLNode<Entry<K,V>>)(node.getRightChild()));
        return Math.abs(leftHeight - rightHeight) > 1;
    }
    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(log(N))
     * @param key whose entry is to be removed from the map
     * @return
     */
    public V remove(K key) {
        //TODO: Left as an exercise.
        // If does not exist a entry with this Key, return null
        // otherwise, remove the node where is the element with this key,
        // "rebalance" from the removal position and return value
        AVLNode<Entry<K,V>> node = (AVLNode<Entry<K,V>>)getNode((BTNode<Entry<K,V>>)(root),key);

        if (node.getElement().key().equals(key)) {
            V oldValue = node.getElement().value();
            AVLNode<Entry<K,V>> leftChild = (AVLNode<Entry<K,V>>)(node.getLeftChild());
            AVLNode<Entry<K,V>> rightChild = (AVLNode<Entry<K,V>>)(node.getRightChild());
            if (node == root) {
                if(node.isLeaf()) root=null;
                else if(node.getLeftChild() != null && node.getRightChild() == null){
                    leftChild.setParent(null);
                    root = leftChild;
                    rebalance(leftChild);
                } else if(node.getLeftChild() == null && node.getRightChild() != null){
                    rightChild.setParent(null);
                    root = rightChild;
                    rebalance(rightChild);
                } else {
                    removeCase3(node);
                }
            } else {
                AVLNode<Entry<K,V>> parent = (AVLNode<Entry<K,V>>)(node.getParent());
                if(parent.getLeftChild() == node){
                    if(node.isLeaf()){
                        parent.setLeftChild(null);
                        rebalance(parent);
                    } else if(node.getLeftChild() != null && node.getRightChild() == null){
                        parent.setLeftChild(node.getLeftChild());
                        leftChild.setParent(parent);
                        rebalance(parent);
                    } else if(node.getLeftChild() == null && node.getRightChild() != null){
                        parent.setLeftChild(node.getRightChild());
                        rightChild.setParent(parent);
                        rebalance(parent);
                    } else {
                        removeCase3(node);
                    }
                } else if(parent.getRightChild() == node) {
                    if (node.isLeaf()) {
                        parent.setRightChild(null);
                        rebalance(parent);
                    } else if (node.getLeftChild() != null && node.getRightChild() == null) {
                        parent.setRightChild(node.getLeftChild());
                        leftChild.setParent(parent);
                        rebalance(parent);
                    } else if (node.getLeftChild() == null && node.getRightChild() != null) {
                        parent.setRightChild(node.getRightChild());
                        rightChild.setParent(parent);
                        rebalance(parent);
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

    private void removeCase3(AVLNode<Entry<K,V>> node){
        AVLNode<Entry<K,V>> leftChild = (AVLNode<Entry<K,V>>)(node.getLeftChild());
        AVLNode<Entry<K,V>> movedNode = leftChild.furtherRightElement();
        node.setElement(movedNode.getElement());
        AVLNode<Entry<K,V>> movedNodeParent = (AVLNode<Entry<K,V>>)movedNode.getParent();
        AVLNode<Entry<K,V>> movedNodeChild = (AVLNode<Entry<K,V>>)movedNode.getLeftChild();

        if(movedNodeParent == node){
            movedNodeParent.setLeftChild(movedNodeChild);
        } else {
            movedNodeParent.setRightChild(movedNodeChild);
        }
        if(movedNodeChild != null){
            movedNodeChild.setParent(movedNodeParent);
        }
        rebalance(movedNodeParent);
    }


}
