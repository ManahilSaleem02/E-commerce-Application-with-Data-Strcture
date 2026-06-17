package com.university.ecommerce.datastructures;

import com.university.ecommerce.model.Order;
import java.util.ArrayList;
import java.util.List;

/**
 * Queue  (used for ORDER PROCESSING)
 * ============================================================
 * WHY A QUEUE?
 *   Orders must be handled fairly: the first customer to order
 *   should be served first. A queue is First In, First Out
 *   (FIFO), which is exactly how a real checkout line works.
 *
 * OPERATIONS:
 *   - enqueue(order)   : place a new order at the BACK
 *   - dequeue()        : process (remove) the order at the FRONT
 *   - getPendingOrders : view all waiting orders (front to back)
 *
 * This is a hand-written queue built on top of an ArrayList.
 * Index 0 is the FRONT of the queue.
 */
public class Queue {

    private List<Order> items;

    public Queue() {
        this.items = new ArrayList<>();
    }

    /**
     * ENQUEUE (Place Order)
     * Add a new order to the back of the queue.
     */
    public void enqueue(Order order) {
        items.add(order);
    }

    /**
     * DEQUEUE (Process Next Order)
     * Remove and return the order at the front. Null if empty.
     */
    public Order dequeue() {
        if (isEmpty()) {
            return null;
        }
        return items.remove(0); // index 0 is the front
    }

    /**
     * PEEK
     * Look at the next order to be processed without removing it.
     */
    public Order peek() {
        if (isEmpty()) {
            return null;
        }
        return items.get(0);
    }

    /**
     * VIEW PENDING ORDERS
     * Return all waiting orders, front to back.
     */
    public List<Order> getPendingOrders() {
        return new ArrayList<>(items);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public int size() {
        return items.size();
    }
}
