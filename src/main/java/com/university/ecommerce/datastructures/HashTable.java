package com.university.ecommerce.datastructures;

import com.university.ecommerce.model.Product;
import java.util.ArrayList;
import java.util.List;

/**
 * HashTable  (used for PRODUCT LOOKUP)
 * ============================================================
 * WHY A HASH TABLE?
 *   We want to add, search, and delete products very fast.
 *   A hash table gives us, on average, O(1) (constant time)
 *   for all three operations. We use the Product ID as the key.
 *
 * HOW IT WORKS (separate chaining):
 *   1. We keep an array of "buckets".
 *   2. A hash function turns a Product ID into an array index.
 *   3. If two IDs land on the same index (a "collision"),
 *      we simply store both in a small list at that index.
 *
 * This is a hand-written hash table so the data structure is
 * visible. We do NOT use Java's built-in HashMap on purpose.
 */
public class HashTable {

    // A Node is one entry (key + value) inside a bucket.
    private static class Node {
        int key;          // the product id
        Product value;    // the product itself
        Node next;        // points to the next entry in the same bucket

        Node(int key, Product value) {
            this.key = key;
            this.value = value;
        }
    }

    private Node[] buckets;   // the array of buckets
    private int capacity;     // number of buckets
    private int size;         // how many products are stored

    public HashTable() {
        this.capacity = 16;   // a small fixed size is fine for a student project
        this.buckets = new Node[capacity];
        this.size = 0;
    }

    /**
     * Hash function: convert a key into an array index.
     * We use modulo so the index always fits inside the array.
     */
    private int hash(int key) {
        return Math.abs(key) % capacity;
    }

    /**
     * ADD PRODUCT
     * Insert a product. If the id already exists we update it.
     */
    public void add(Product product) {
        int index = hash(product.getId());
        Node head = buckets[index];

        // First check if this id already exists in the bucket.
        Node current = head;
        while (current != null) {
            if (current.key == product.getId()) {
                current.value = product; // update existing product
                return;
            }
            current = current.next;
        }

        // Not found, so add a new node at the front of the bucket.
        Node newNode = new Node(product.getId(), product);
        newNode.next = head;
        buckets[index] = newNode;
        size++;
    }

    /**
     * SEARCH PRODUCT
     * Return the product with the given id, or null if not found.
     */
    public Product search(int id) {
        int index = hash(id);
        Node current = buckets[index];
        while (current != null) {
            if (current.key == id) {
                return current.value; // found it
            }
            current = current.next;
        }
        return null; // not found
    }

    /**
     * DELETE PRODUCT
     * Remove the product with the given id. Returns true if removed.
     */
    public boolean delete(int id) {
        int index = hash(id);
        Node current = buckets[index];
        Node previous = null;

        while (current != null) {
            if (current.key == id) {
                if (previous == null) {
                    // removing the first node in the bucket
                    buckets[index] = current.next;
                } else {
                    previous.next = current.next;
                }
                size--;
                return true;
            }
            previous = current;
            current = current.next;
        }
        return false; // id was not found
    }

    /**
     * Return ALL products as a normal list.
     * Used to show the full product table on the website.
     */
    public List<Product> getAllProducts() {
        List<Product> all = new ArrayList<>();
        for (Node bucket : buckets) {
            Node current = bucket;
            while (current != null) {
                all.add(current.value);
                current = current.next;
            }
        }
        return all;
    }

    public int getSize() {
        return size;
    }
}
