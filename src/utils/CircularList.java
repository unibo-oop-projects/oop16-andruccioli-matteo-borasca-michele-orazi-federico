package utils;

/**
 * 
 * An immutable Circular list of elements of type X.
 * A circular list is constructed from a standard list, when the end of the list
 * is reached the pointer returns to the beginning.
 * 
 * @param <X>
 *      the type of the elements contained in the list.
 * 
 */
public interface CircularList<X> {

    /**
     * 
     * @return the size of the list.
     * 
     */
    int size();

    /**
     * 
     * @return the element at the head of the list.
     */
    X getHead();

    /**
     * 
     * @param x
     *            the element to find in the list.
     * @return true if the list contains the item x.
     */
    boolean contains(X x);

    /**
     * Shifts all the list of one position, in case the end of the list is
     * reached the pointer return to the head.
     */
    void shift();

    /**
     * Remove an element from the list.
     * 
     * @param x
     *            the element to remove.
     */
    void remove(X x);

    /**
     * 
     * @return true if the list is empty.
     * 
     */
    boolean isEmpty();

    /**
     * 
     * @return the next elements of the list without shifting.
     */
    X getNext();
}
