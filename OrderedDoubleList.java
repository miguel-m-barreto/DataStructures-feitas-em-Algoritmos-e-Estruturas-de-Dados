package dataStructures;

import java.io.Serializable;
import java.security.Key;

public class OrderedDoubleList<K extends Comparable<K>,V> implements OrderedDictionary<K,V>{

    static final long serialVersionUID = 0L;

    protected ODLNode<K,V> head;
    protected ODLNode<K,V> tail;
    protected int currentSize;

    /**
     * Constructor of an empty double linked list.
     * head and tail are initialized as null.
     * currentSize is initialized as 0.
     */
    public OrderedDoubleList( )
    {
        head = null;
        tail = null;
        currentSize = 0;
    }

    public boolean isEmpty( )
    {
        return currentSize == 0;
    }

    @Override
    public V remove(K key) {
        ODLNode<K,V> node = this.findNode(key);
        if (node == null){
            return null;
        }
        if ( node == head )
            this.removeFirstNode();
        else if ( node == tail )
            this.removeLastNode();
        else
            this.removeMiddleNode(node);
        return node.getValue();
    }

    @Override
    public V find( K key ){
        ODLNode<K,V> node = this.findNode(key);
        if (node == null) return null;
        return node.getValue();
    }


    public Entry minEntry() throws EmptyDictionaryException {
        if ( this.isEmpty() )
            throw new EmptyDictionaryException();
        return head.getEntry();
    }


    public Entry maxEntry() throws EmptyDictionaryException {
        if ( this.isEmpty() )
            throw new EmptyDictionaryException();
        return tail.getEntry();
    }

    public Iterator<Entry<K,V>> iterator( ){
       return new OrderedDoubleListIterator<K,V>(head, tail);
    }

    public int size(){
        return currentSize;
    }

    public V insert( K key, V value ) {
        Entry<K,V> entry = new EntryClass<K,V>(key,value);
        ODLNode<K,V> node = this.findNode(key);
        if(node != null){
            V val = node.getValue();
            node.setValue(value);
            return val;
        }
        else {
            if (this.isEmpty()){
                this.addFirst(key, value);
                return null;
            }
            int index = 0;
            ODLNode<K,V> current = head;
            while (current.getNext() != null) {
                index++;
                current = current.getNext();
            }
            this.add(index, key, value);
            return null;
        }
    }

    /**
     * Returns the node at the specified position in the list.
     * Pre-condition: position ranges from 0 to currentSize-1.
     * @param position - position of list element to be returned
     * @return DoubleListNode<E> at position
     */
    protected ODLNode<K,V> getNode(int position )
    {
        ODLNode<K,V> node;

        if ( position <= ( currentSize - 1 ) / 2 )
        {
            node = head;
            for ( int i = 0; i < position; i++ )
                node = node.getNext();
        }
        else
        {
            node = tail;
            for ( int i = currentSize - 1; i > position; i-- )
                node = node.getPrev();

        }
        return node;
    }

    protected void addFirst(K key, V value)
    {
        ODLNode<K,V> newNode = new ODLNode<K,V>(key, value, null, head);
        if ( this.isEmpty() )
            tail = newNode;
        else
            head.setPrev(newNode);
        head = newNode;
        currentSize++;
    }


    protected void addLast(K key, V value){
        ODLNode<K,V> newNode = new ODLNode<K,V>(key, value, tail, null);
        if (this.isEmpty())
            head = newNode;
        else
            tail.setNext(newNode);
        tail = newNode;
        currentSize++;
    }


    /**
     * Inserts the specified element at the specified position in the list.
     * Pre-condition: position ranges from 1 to currentSize-1.
     * @param position - middle position for insertion of element
     * @param key - element to be inserted at middle position
     * @param value -
     */
    protected void addMiddle( int position, K key, V value)
    {
        ODLNode<K,V> prevNode = this.getNode(position - 1);
        ODLNode<K,V> nextNode = prevNode.getNext();
        ODLNode<K,V> newNode = new ODLNode<K,V>(key, value, prevNode, nextNode);
        prevNode.setNext(newNode);
        nextNode.setPrev(newNode);
        currentSize++;
    }


    protected void add( int position, K key, V value ) throws InvalidPositionException
    {
        if ( position < 0 || position > currentSize )
            throw new InvalidPositionException();

        if ( position == 0 )
            this.addFirst(key, value);
        else if ( position == currentSize )
            this.addLast(key, value);
        else
            this.addMiddle(position, key, value);
    }


    /**
     * Removes the first node in the list.
     * Pre-condition: the list is not empty.
     */
    protected void removeFirstNode( )
    {
        head = head.getNext();
        if ( head == null )
            tail = null;
        else
            head.setPrev(null);
        currentSize--;
    }

    /**
     * Removes the last node in the list.
     * Pre-condition: the list is not empty.
     */
    protected void removeLastNode( )
    {
        tail = tail.getPrev();
        if ( tail == null )
            head = null;
        else
            tail.setNext(null);
        currentSize--;

    }


    /**
     * Removes the specified node from the list.
     * Pre-condition: the node is neither the head nor the tail of the list.
     * @param node - middle node to be removed
     */
    protected void removeMiddleNode( ODLNode<K,V> node )
    {
        ODLNode<K,V> previous = node.getPrev();
        ODLNode<K,V> next = node.getNext();
        previous.setNext(next);
        next.setPrev(previous);
        currentSize--;
    }


    /**
     * Returns the node with the first occurrence of the specified element
     * in the list, if the list contains the element.
     * Otherwise, returns null.
     * @param key - key to be searched
     * @return DoubleListNode<E> where element was found, null if not found
     */
    protected ODLNode<K,V> findNode(K key )
    {
        ODLNode<K,V> node = head;
        while (node != null){
            if (node.getKey().equals(key)) return node;
            node = node.getNext();
        }
        return null;
    }

}
