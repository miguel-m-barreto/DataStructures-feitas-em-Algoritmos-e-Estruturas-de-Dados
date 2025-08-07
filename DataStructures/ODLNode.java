package dataStructures;

import java.io.Serializable;

public class ODLNode<K extends Comparable,V> implements Serializable {

    /**
     * Serial Version UID of the Class.
     */
    static final long serialVersionUID = 0L;


    /**
     * Entry stored in the node.
     */
    private EntryClass<K,V> entry;

    /**
     * (Pointer to) the left child.
     *
     */
    private ODLNode<K,V> prev;

    /**
     * (Pointer to) the right child.
     *
     */
    private ODLNode<K,V> next;


    /**
     * Constructor for ODL nodes
     *
     * @param key to be stored in this ODL tree node
     * @param value to be stored in this ODL tree node
     * @param previous sub-tree of this node
     * @param next sub-tree of this node
     */
    public ODLNode( K key, V value, ODLNode<K,V> previous, ODLNode<K,V> next )
    {
        entry = new EntryClass<K,V>(key, value);
        prev = previous;
        this.next = next;
    }


    /**
     * Constructor for ODL nodes
     *
     * @param key to be stored in this ODL tree node
     * @param value to be stored in this ODL tree node
     */
    public ODLNode( K key, V value )
    {
        this(key, value, null, null);
    }


    /**
     * Returns the entry (key and value) of the current node.
     *
     * @return
     */
    public EntryClass<K,V> getEntry( )
    {
        return entry;
    }


    /**
     * Returns the key of the current node.
     *
     * @return
     */
    public K getKey( )
    {
        return entry.getKey();
    }


    /**
     * Returns the value of the current node.
     *
     * @return
     */
    public V getValue( )
    {
        return entry.getValue();
    }


    /**
     * Returns the left child node of the current node.
     *
     * @return
     */
    public ODLNode<K,V> getPrev( )
    {
        return prev;
    }


    /**
     * Returns the right child node of the current node.
     *
     * @return
     */
    public ODLNode<K,V> getNext( )
    {
        return next;
    }


    /**
     * Assigns a new entry (key and value) to the current ODL node
     *
     * @param newEntry
     */
    public void setEntry( EntryClass<K,V> newEntry )
    {
        entry = newEntry;
    }


    /**
     * Assigns new a key and value to the current ODL node
     *
     * @param newKey
     * @param newValue
     */
    public void setEntry( K newKey, V newValue )
    {
        entry.setKey(newKey);
        entry.setValue(newValue);
    }


    /**
     * Sets the new key of the current node.
     *
     * @param newKey
     */
    public void setKey( K newKey )
    {
        entry.setKey(newKey);
    }


    /**
     * Sets the new value object of the current node.
     *
     * @param newValue
     */
    public void setValue( V newValue )
    {
        entry.setValue(newValue);
    }


    /**
     * Sets the new left child node of the this node
     *
     * @param newPrev the new left child node of the current node
     */
    public void setPrev( ODLNode<K,V> newPrev )
    {
        prev = newPrev;
    }


    /**
     * Sets the new right child node of the this node
     *
     * @param newNext the new right child node of the current node
     */
    public void setNext( ODLNode<K,V> newNext )
    {
        next = newNext;
    }


}
