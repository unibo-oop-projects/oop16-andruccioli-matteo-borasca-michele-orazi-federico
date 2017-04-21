package utils;

import java.util.ArrayList;
import java.util.List;

/**
 * 
 * Implementation of the circular list.
 *
 * @param <X>
 */
public class CircularListImpl<X> implements CircularList<X> {

    private List<X> list;
    private int head;

    /**
     * 
     * Constructor for the CircularListImpl.
     * 
     * @param list
     *            list of elements to transform in CircularList.
     */
    public CircularListImpl(final List<X> list) {
        this.list = new ArrayList<X>(list);
        this.head = 0;
    }

    /**
     * 
     * Empty constructor.
     * 
     */
    public CircularListImpl() {
        this.head = 0;
    }

    @Override
    public int size() {
        return this.list.size();
    }

    @Override
    public boolean contains(final X x) {
        return this.list.contains(x);
    }

    @Override
    public void shift() {
        if (this.head >= this.list.size() - 1) {
            this.head = 0;
        } else {
            this.head++;
        }
    }

    @Override
    public void remove(final X x) {
        list.remove(this.list.indexOf(x));
    }

    @Override
    public X getHead() {
        return this.list.get(0);
    }

    @Override
    public boolean isEmpty() {
        return this.list.isEmpty();
    }

}
