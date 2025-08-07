package dataStructures;

import java.io.Serializable;

/**
 * Iterator Abstract Data Type 
 * Includes description of general methods for one way iterator.
 * @author AED  Team
 * @version 1.0
 * @param <E> Generic Element
 * 
 */
public interface Iterator<E> extends Serializable
{

    /** 
     * Returns true if next would return an element 
     * rather than throwing an exception.
     * @return true iff the iteration has more elements
     */
	boolean hasNext( );

    /**
     * Returns the next element in the iteration.
     * @return the next element in the iteration
     * @throws NoSuchElementException - if call is made without verifying pre-condition
     */
    E next( ) throws NoSuchElementException;

    /**
     * Restarts the iteration.
     * After rewind, if the iteration is not empty,
     * next will return the first element in the iteration.
     */


    /**
     * Returns true if previous would return an element
     * rather than throwing an exception.
     * @return true iff the iteration has more elements in the reverse direction
     */
    boolean hasPrevious( );

    /**
     * Returns the previous element in the iteration.
     * @return previous element in the iteration
     * @throws NoSuchElementException - if call is made without verifying pre-condition
     */
    E previous( ) throws NoSuchElementException;

    /**
     * Restarts the iteration in the reverse direction.
     * After fullForward, if the iteration is not empty,
     * previous will return the last element in the iteration.
     */
    void fullForward( );

    void rewind( );

}
