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
        this.list = new ArrayList<>();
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
        return this.list.get(this.head);
    }

    @Override
    public boolean isEmpty() {
        return this.list.isEmpty();
    }

    @Override
    public X getNext() {
        if (this.head >= this.list.size() - 1) {
            return this.list.get(0);
        }
        return this.list.get(this.head + 1);
    }

    @Override
    public String toString() {
        String temp = "[";
        for (int i = this.head; i < this.list.size(); i++) {
            temp += this.list.get(i).toString() + ", ";
        }
        for (int i = 0; i < this.head; i++) {
            temp += this.list.get(i).toString() + ", ";
        }
        temp += "]";
        return temp;
    }

}
