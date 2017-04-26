package utils;

import java.util.ArrayList;
import java.util.List;

/**
 * 
 * An immutable Circular list of elements of type X.
 * A circular list is constructed from a standard list, when the end of the list
 * is reached the pointer returns to the beginning.
 * 
 * @param <E>
 *      the type of the elements contained in the list.
 * 
 */
public class CircularList<E> extends ArrayList<E> {
    /**
     * 
     */
    private static final long serialVersionUID = -2338716826227827024L;

    private int head;

    /**
     * @param list
     *          The list object to transform in circular list.
     */
    public CircularList(final List<E> list) {
        super(list);
        this.head = 0;
    }

    /**
     * Constructor without arguments.
     */
    public CircularList() {
        this.head = 0;
    }

    /**
     * @return 
     *          The element at the head of the list.
     */
    public E getHead() {
        return super.get(head);
    }

    /**
     * @return 
     *          The next elements of the list without shifting.
     */
    public E getNext() {
        if (this.head == (super.size() - 1)) {
            return super.get(0);
        }
        return super.get(head + 1);
    }

    /**
     * Shifts all the list of one position, in case the end of the list is
     * reached the pointer return to the head.
     */
    public void shift() {
        if (this.head == super.size() - 1) {
            this.head = 0;
        }
        this.head++;
    }

    @Override
    public String toString() {
        String temp = "[";
        for (int i = this.head; i < super.size(); i++) {
            temp += super.get(i).toString() + ", ";
        }
        for (int i = 0; i < this.head; i++) {
            temp += super.get(i).toString() + ", ";
        }
        temp += "]";
        return temp;
    }
}
