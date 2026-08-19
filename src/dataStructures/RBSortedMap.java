package dataStructures;

import java.io.*;

public class RBSortedMap <K extends Comparable<K>,V> extends AdvancedBSTree<K,V> implements Serializable {

    /**
     * Time Complexity: Best case -> O(N) and Worst Case -> O(N)
     * @param oos
     * @throws IOException
     */
    @Serial
    private void writeObject(ObjectOutputStream oos) throws IOException {
        oos.defaultWriteObject();
        oos.writeInt(currentSize);
        Iterator<Entry<K,V>> it = this.iterator();
        while (it.hasNext()) {
            oos.writeObject(it.next());
        }
        oos.flush();
    }

    /**
     * Time Complexity: Best case -> O(Nlog(N)) and Worst Case -> O(Nlog(N))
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
            Entry<K,V> element = (Entry<K,V>) ois.readObject();
            put(element.key(), element.value());
        }
    }

    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(log(N))
     * @param key
     * @param value
     * @return
     *
     */
    public V put(K key, V value) {
        //TODO: Left as an exercise.
        // If exists a entry with this Key, update the node with new element
        // and return the old value of the entry
        // otherwise, insert the newNode, "rebalance" or “recoloring” from the insertion position
        // and return value

        Entry<K, V> entry = new Entry<>(key, value);
        if(root==null) {
            root = new RBNode<>(entry);
            ((RBNode<Entry<K,V>>) root).setBlack();
            currentSize++;
            return null;
        }
        RBNode<Entry<K,V>> node = (RBNode<Entry<K,V>>)getNode((BTNode<Entry<K,V>>)(root),key);
        if(node.getElement().key().equals(key)) {
            V oldValue = node.getElement().value();
            node.setElement(entry);
            return oldValue;
        }
        RBNode<Entry<K,V>> parent = node;
        RBNode<Entry<K,V>> newNode = new RBNode<>(entry, parent);
        if (key.compareTo(parent.getElement().key()) < 0) {
            parent.setLeftChild(newNode);
        } else  {
            parent.setRightChild(newNode);
        }
        currentSize++;
        rebalancePut(newNode);
        return null;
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
        // "rebalance" or “recoloring” from the removal position and return value

        RBNode<Entry<K,V>> node = (RBNode<Entry<K,V>>)getNode((BTNode<Entry<K,V>>)(root),key);

        if (node.getElement().key().equals(key)) {
            V oldValue = node.getElement().value();
            RBNode<Entry<K,V>> leftChild = (RBNode<Entry<K,V>>)(node.getLeftChild());
            RBNode<Entry<K,V>> rightChild = (RBNode<Entry<K,V>>)(node.getRightChild());
            if (node == root) {
                if(node.isLeaf()) root=null;
                else if(node.getLeftChild() != null && node.getRightChild() == null){
                    leftChild.setParent(null);
                    root = leftChild;
                    rebalanceRem(leftChild);
                } else if(node.getLeftChild() == null && node.getRightChild() != null){
                    rightChild.setParent(null);
                    root = rightChild;
                    rebalanceRem(rightChild);
                } else {
                    removeCase3(node);
                }
            } else {
                RBNode<Entry<K,V>> parent = (RBNode<Entry<K,V>>)(node.getParent());
                if(parent.getLeftChild() == node){
                    if(node.isLeaf()){
                        parent.setLeftChild(null);
                        rebalanceRem(parent);
                    } else if(node.getLeftChild() != null && node.getRightChild() == null){
                        parent.setLeftChild(node.getLeftChild());
                        leftChild.setParent(parent);
                        rebalanceRem(parent);
                    } else if(node.getLeftChild() == null && node.getRightChild() != null){
                        parent.setLeftChild(node.getRightChild());
                        rightChild.setParent(parent);
                        rebalanceRem(parent);
                    } else {
                        removeCase3(node);
                    }
                } else if(parent.getRightChild() == node) {
                    if (node.isLeaf()) {
                        parent.setRightChild(null);
                        rebalanceRem(parent);
                    } else if (node.getLeftChild() != null && node.getRightChild() == null) {
                        parent.setRightChild(node.getLeftChild());
                        leftChild.setParent(parent);
                        rebalanceRem(parent);
                    } else if (node.getLeftChild() == null && node.getRightChild() != null) {
                        parent.setRightChild(node.getRightChild());
                        rightChild.setParent(parent);
                        rebalanceRem(parent);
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

    private void removeCase3(RBNode<Entry<K,V>> node){
        RBNode<Entry<K,V>> leftChild = (RBNode<Entry<K,V>>)(node.getLeftChild());
        RBNode<Entry<K,V>> movedNode = leftChild.furtherRightElement();
        node.setElement(movedNode.getElement());
        RBNode<Entry<K,V>> movedNodeParent = (RBNode<Entry<K,V>>)movedNode.getParent();
        RBNode<Entry<K,V>> movedNodeChild = (RBNode<Entry<K,V>>)movedNode.getLeftChild();

        if(movedNodeParent == node){
            movedNodeParent.setLeftChild(movedNodeChild);
        } else {
            movedNodeParent.setRightChild(movedNodeChild);
        }
        if(movedNodeChild != null){
            movedNodeChild.setParent(movedNodeParent);
        }
        rebalanceRem(movedNodeParent);
    }

    /**
     * Time Complexity: Best case -> O(1) and Worst Case -> O(log(N))
     * @param node
     */
    private void rebalancePut(RBNode<Entry<K,V>> node) {
        if(node == root) {node.setBlack(); return;}
        RBNode<Entry<K,V>> parent = (RBNode<Entry<K,V>>) node.getParent();
        if(parent == null || parent.isBlack()) return;

        RBNode<Entry<K,V>> grandParent = (RBNode<Entry<K,V>>)(parent.getParent());
        RBNode<Entry<K,V>> uncle = null;
        if (grandParent != null) {
            uncle = (grandParent.getLeftChild() == parent) ?
                    (RBNode<Entry<K,V>>) grandParent.getRightChild() :
                    (RBNode<Entry<K,V>>) grandParent.getLeftChild();
        }

        if(isRed(uncle)){
            parent.setBlack();
            uncle.setBlack();
            grandParent.setRed();
            rebalancePut(grandParent);
        } else {
            RBNode<Entry<K,V>> newSubtreeRoot = (RBNode<Entry<K,V>>) restructure(node);
            newSubtreeRoot.setBlack();
            ((RBNode<Entry<K,V>>)newSubtreeRoot.getLeftChild()).setRed();
            ((RBNode<Entry<K,V>>)newSubtreeRoot.getRightChild()).setRed();
        }

    }
    /**
     * Time Complexity: Best and Worst Case -> O(log(N))
     * @param node
     */
    private void rebalanceRem(RBNode<Entry<K,V>> node) {
        if(node == root) return;

        if(node != null && node.isRed()){
            node.setBlack();
            return;
        }
        if(node != null && node.isBlack()){
            RBNode<Entry<K,V>> parent = (RBNode<Entry<K,V>>)(node.getParent());
            RBNode<Entry<K,V>> sibling = (node == parent.getLeftChild()) ?
                                         (RBNode<Entry<K,V>>)parent.getRightChild():
                                         (RBNode<Entry<K,V>>)parent.getLeftChild();

            if(sibling == null){
                if(isRed(parent)){
                    parent.setBlack();
                } else rebalanceRem(parent);
                return;
            }
            if(isRed(sibling)){
                sibling.setBlack();
                parent.setRed();
                restructure(sibling);
                parent = (RBNode<Entry<K,V>>)(node.getParent());
                sibling = (node == parent.getLeftChild()) ?
                        (RBNode<Entry<K,V>>)parent.getRightChild():
                        (RBNode<Entry<K,V>>)parent.getLeftChild();
            }
            if(sibling == null){
                if(isRed(parent)){
                    parent.setBlack();
                } else rebalanceRem(parent);
                return;
            }
            RBNode<Entry<K,V>> leftNephew = (RBNode<Entry<K,V>>)(sibling.getLeftChild());
            RBNode<Entry<K,V>> rightNephew = (RBNode<Entry<K,V>>)(sibling.getRightChild());

            boolean hasRedNephew = isRed(leftNephew) || isRed(rightNephew);
            if(!hasRedNephew){
                sibling.setRed();
                if(isRed(parent)){
                    parent.setBlack();
                } else rebalanceRem(parent);
            } else {
                RBNode<Entry<K,V>> nephew;
                if(node == parent.getLeftChild()){
                    nephew = isRed(rightNephew) ? rightNephew : leftNephew;
                } else nephew = isRed(leftNephew) ? leftNephew : rightNephew;

                boolean exParentIsRed = isRed(parent);

                RBNode<Entry<K,V>> newSubtreeNode = (RBNode<Entry<K,V>>) restructure(nephew);

                if(exParentIsRed) newSubtreeNode.setRed();
                else newSubtreeNode.setBlack();
                if(newSubtreeNode.getLeftChild() != null) ((RBNode<Entry<K,V>>) newSubtreeNode.getLeftChild()).setBlack();
                if(newSubtreeNode.getRightChild() != null) ((RBNode<Entry<K,V>>) newSubtreeNode.getRightChild()).setBlack();

            }
        }
    }
    private boolean isRed(RBNode<Entry<K,V>> node){
        return node != null && node.isRed();
    }



}
