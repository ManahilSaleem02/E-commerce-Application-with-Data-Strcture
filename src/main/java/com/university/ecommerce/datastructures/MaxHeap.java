package com.university.ecommerce.datastructures;

import com.university.ecommerce.model.Product;
import java.util.ArrayList;
import java.util.List;

/**
 * MaxHeap  (used for BEST SELLING PRODUCTS)
 * ============================================================
 * WHY A MAX HEAP?
 *   We want to quickly find the products with the HIGHEST
 *   sales count. A max heap always keeps the largest element
 *   at the top (the root), so pulling out the best seller is
 *   very fast.
 *
 * HOW IT WORKS:
 *   A heap is a "complete binary tree" stored inside an array.
 *   For a node at index i:
 *       parent      = (i - 1) / 2
 *       left child  = 2*i + 1
 *       right child = 2*i + 2
 *   In a MAX heap, every parent is >= its children.
 *
 * We compare products by their salesCount.
 */
public class MaxHeap {

    private List<Product> heap;

    public MaxHeap() {
        this.heap = new ArrayList<>();
    }

    /**
     * INSERT (Track Sales Count)
     * Add a product, then "bubble it up" to keep the heap valid.
     */
    public void insert(Product product) {
        heap.add(product);              // add at the end
        bubbleUp(heap.size() - 1);      // move it up if needed
    }

    // Move a node up while it is bigger than its parent.
    private void bubbleUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;
            if (heap.get(index).getSalesCount() > heap.get(parent).getSalesCount()) {
                swap(index, parent);
                index = parent;
            } else {
                break; // heap rule satisfied, stop
            }
        }
    }

    /**
     * EXTRACT MAX
     * Remove and return the product with the highest sales count.
     */
    public Product extractMax() {
        if (heap.isEmpty()) {
            return null;
        }
        Product max = heap.get(0);                 // the root is the max
        Product last = heap.remove(heap.size() - 1);
        if (!heap.isEmpty()) {
            heap.set(0, last);   // move last item to the root
            bubbleDown(0);       // then push it down to fix the heap
        }
        return max;
    }

    // Move a node down while a child is bigger than it.
    private void bubbleDown(int index) {
        int size = heap.size();
        while (true) {
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            int largest = index;

            if (left < size
                    && heap.get(left).getSalesCount() > heap.get(largest).getSalesCount()) {
                largest = left;
            }
            if (right < size
                    && heap.get(right).getSalesCount() > heap.get(largest).getSalesCount()) {
                largest = right;
            }
            if (largest == index) {
                break; // no bigger child, we are done
            }
            swap(index, largest);
            index = largest;
        }
    }

    private void swap(int i, int j) {
        Product temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }

    /**
     * SHOW TOP N BEST SELLERS
     * Returns the top "count" products in descending sales order.
     *
     * Note: extractMax() empties the heap, so we work on a COPY
     * and rebuild afterwards. For a student project this simple
     * approach is clear and correct.
     */
    public List<Product> getTopSellers(int count) {
        // Save the current contents so we can restore them.
        List<Product> backup = new ArrayList<>(heap);

        List<Product> top = new ArrayList<>();
        for (int i = 0; i < count && !heap.isEmpty(); i++) {
            top.add(extractMax());
        }

        // Restore the heap so it can be reused later.
        heap = backup;
        return top;
    }

    public int size() {
        return heap.size();
    }
}
