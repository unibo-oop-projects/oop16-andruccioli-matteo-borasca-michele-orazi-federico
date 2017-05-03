package utils;

import java.util.ArrayList;
import java.util.List;

/**
 * 
 * Implementation of the interface CircularList<E>.
 *
 * @param <E>
 *            The type of the elements contained in the list.
 */
public class CircularListImpl<E> extends ArrayList<E> implements CircularList<E> {

    /**
     * 
     */
    private static final long serialVersionUID = -3108274240646179285L;

    private int head;

    /**
     * The constructor of the circular list.
     * 
     * @param list
     *          The list to convert to circular list.
     */
    public CircularListImpl(final List<E> list) {
        super(list);
        this.head = 0;
    }

    @Override
    public void shift() {
        if (this.head == super.size() - 1) {
            this.head = 0;
        }
        this.head++;
    }

    @Override
    public E getNext() {
        if (this.head >= (super.size() - 1)) {
            return super.get(0);
        }
        return super.get(head + 1);
    }

    @Override
    public E getHead() {
        return super.get(head);
    }

    @Override
    public int size() {
        return super.size();
    }

    @Override
    public boolean isEmpty() {
        return super.isEmpty();
    }

    @Override
    public boolean contains(final Object elem) {
        return super.contains(elem);
    }

    @Override
    public boolean remove(final Object elem) {
        return super.remove(elem);
    }

}
