package com.university.ecommerce.datastructures;

import com.university.ecommerce.model.Product;
import java.util.ArrayList;
import java.util.List;

/**
 * Stack  (used for BROWSING HISTORY / RECENTLY VIEWED)
 * ============================================================
 * WHY A STACK?
 *   When a user views products, the MOST RECENTLY viewed one
 *   should appear first. A stack is Last In, First Out (LIFO):
 *   the last item pushed is the first item we see. That matches
 *   "recently viewed" perfectly.
 *
 * OPERATIONS:
 *   - push(product) : record that a product was viewed
 *   - peek()        : look at the most recently viewed product
 *   - getHistory()  : list everything from newest to oldest
 *
 * This is a hand-written stack built on top of an ArrayList.
 */
public class Stack {

    // We store items in a list. The END of the list is the TOP
    // of the stack (the most recent item).
    private List<Product> items;

    public Stack() {
        this.items = new ArrayList<>();
    }

    /**
     * PUSH (View Product)
     * Add a product to the top of the stack.
     */
    public void push(Product product) {
        items.add(product);
    }

    /**
     * PEEK (Most Recently Viewed)
     * Look at the top item WITHOUT removing it. Null if empty.
     */
    public Product peek() {
        if (isEmpty()) {
            return null;
        }
        return items.get(items.size() - 1);
    }

    /**
     * POP
     * Remove and return the top item. Null if empty.
     */
    public Product pop() {
        if (isEmpty()) {
            return null;
        }
        return items.remove(items.size() - 1);
    }

    /**
     * DISPLAY BROWSING HISTORY
     * Return all viewed products from NEWEST to OLDEST.
     */
    public List<Product> getHistory() {
        List<Product> history = new ArrayList<>();
        // Walk the list backwards so newest comes first.
        for (int i = items.size() - 1; i >= 0; i--) {
            history.add(items.get(i));
        }
        return history;
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public int size() {
        return items.size();
    }
}
