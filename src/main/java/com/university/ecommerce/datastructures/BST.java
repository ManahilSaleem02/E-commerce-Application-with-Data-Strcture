package com.university.ecommerce.datastructures;

import java.util.ArrayList;
import java.util.List;

/**
 * BST - Binary Search Tree  (used for PRODUCT CATEGORIES)
 * ============================================================
 * WHY A BST?
 *   We want categories stored in SORTED (alphabetical) order
 *   and we want to SEARCH for a category quickly.
 *   A binary search tree gives us:
 *     - sorted output using an in-order traversal
 *     - fast search (on average O(log n))
 *
 * RULES OF A BST:
 *   - Every node has a value (here, a category name).
 *   - Names smaller (alphabetically) go to the LEFT child.
 *   - Names larger go to the RIGHT child.
 *
 * In-order traversal (Left -> Node -> Right) always visits the
 * names in sorted order. That is how we display categories.
 */
public class BST {

    // A node holds one category name and links to two children.
    private static class Node {
        String category;
        Node left;
        Node right;

        Node(String category) {
            this.category = category;
        }
    }

    private Node root; // the top of the tree

    /**
     * ADD CATEGORY
     * Public method to insert a new category name.
     */
    public void add(String category) {
        root = insert(root, category);
    }

    // Helper that walks the tree and inserts at the right spot.
    private Node insert(Node node, String category) {
        // Empty spot found -> create the new node here.
        if (node == null) {
            return new Node(category);
        }

        // Compare names alphabetically. (Ignore upper/lower case.)
        int compare = category.compareToIgnoreCase(node.category);

        if (compare < 0) {
            node.left = insert(node.left, category);   // go left
        } else if (compare > 0) {
            node.right = insert(node.right, category);  // go right
        }
        // If compare == 0 the category already exists, so we do nothing
        // (no duplicates).

        return node;
    }

    /**
     * SEARCH CATEGORY
     * Return true if the category exists in the tree.
     */
    public boolean search(String category) {
        Node current = root;
        while (current != null) {
            int compare = category.compareToIgnoreCase(current.category);
            if (compare == 0) {
                return true;          // found
            } else if (compare < 0) {
                current = current.left;  // search left half
            } else {
                current = current.right; // search right half
            }
        }
        return false; // not found
    }

    /**
     * DISPLAY CATEGORIES IN SORTED ORDER
     * Uses in-order traversal (Left -> Node -> Right).
     */
    public List<String> getSortedCategories() {
        List<String> result = new ArrayList<>();
        inOrder(root, result);
        return result;
    }

    // Recursive in-order traversal that fills the result list.
    private void inOrder(Node node, List<String> result) {
        if (node == null) {
            return;
        }
        inOrder(node.left, result);    // 1. visit left subtree
        result.add(node.category);     // 2. visit this node
        inOrder(node.right, result);   // 3. visit right subtree
    }

    public int size() {
        return getSortedCategories().size();
    }
}
