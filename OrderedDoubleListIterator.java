package dataStructures;

public class OrderedDoubleListIterator<K extends Comparable,V> implements TwoWayIterator< Entry<K,V>> {

    /**
     * Serial Version UID of the Class
     */
    static final long serialVersionUID = 0L;

    protected ODLNode<K,V> firstNode;

    protected ODLNode<K,V> lastNode;

    protected ODLNode<K,V> nextToReturn;

    protected ODLNode<K,V> prevToReturn;

    /**
     * DoublyLLIterator constructor
     * @param first - Node with the first element of the iteration
     * @param last - Node with the last element of the iteration
     */
    public OrderedDoubleListIterator(ODLNode<K,V> first, ODLNode<K,V> last)
    {
        firstNode = first;
        lastNode = last;
        this.rewind();
    }


    @Override
    public boolean hasNext() {
        return nextToReturn != null;
    }

    @Override
    public Entry next() throws NoSuchElementException {
        if ( !this.hasNext() )
            throw new NoSuchElementException();

        Entry entry = nextToReturn.getEntry();
        prevToReturn = nextToReturn.getPrev();
        nextToReturn = nextToReturn.getNext();
        return entry;
    }

    @Override
    public void rewind() {
        nextToReturn = firstNode;
        prevToReturn = null;
    }

    @Override
    public boolean hasPrevious() {
        return false;
    }

    @Override
    public Entry previous() throws NoSuchElementException {
        if ( !this.hasPrevious() )
            throw new NoSuchElementException();

        Entry entry= prevToReturn.getEntry();
        nextToReturn = prevToReturn.getNext();
        prevToReturn = prevToReturn.getPrev();
        return entry;
    }

    @Override
    public void fullForward() {
        prevToReturn = lastNode;
        nextToReturn = null;
    }
}
