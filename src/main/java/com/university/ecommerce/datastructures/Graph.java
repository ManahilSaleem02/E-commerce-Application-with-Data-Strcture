package com.university.ecommerce.datastructures;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Graph  (used for PRODUCT RECOMMENDATIONS)
 * ============================================================
 * WHY A GRAPH?
 *   "Frequently bought together" is naturally a graph:
 *   each product is a NODE (vertex), and an EDGE between two
 *   products means people often buy them together.
 *
 *   Example:
 *       Laptop -> Mouse
 *       Laptop -> Keyboard
 *   When the user views "Laptop", we recommend its neighbours:
 *   Mouse and Keyboard.
 *
 * HOW IT WORKS (adjacency list):
 *   We store, for each product name, a list of related product
 *   names. We make the edges UNDIRECTED (both ways) because if
 *   A goes with B, then B also goes with A.
 */
public class Graph {

    // Each product name maps to a list of related product names.
    private Map<String, List<String>> adjacencyList;

    public Graph() {
        this.adjacencyList = new HashMap<>();
    }

    /**
     * Add a product as a node in the graph (no edges yet).
     */
    public void addProduct(String productName) {
        adjacencyList.putIfAbsent(productName, new ArrayList<>());
    }

    /**
     * ADD EDGE (Frequently Bought Together)
     * Connect two products. Stored both ways so the relationship
     * works in either direction.
     */
    public void addRelation(String productA, String productB) {
        addProduct(productA);
        addProduct(productB);

        // Add B to A's list (avoid duplicates)
        if (!adjacencyList.get(productA).contains(productB)) {
            adjacencyList.get(productA).add(productB);
        }
        // Add A to B's list (undirected edge)
        if (!adjacencyList.get(productB).contains(productA)) {
            adjacencyList.get(productB).add(productA);
        }
    }

    /**
     * RELATED PRODUCT RECOMMENDATIONS
     * Return the list of products connected to the given product.
     */
    public List<String> getRecommendations(String productName) {
        // If the product is not in the graph, return an empty list.
        return adjacencyList.getOrDefault(productName, new ArrayList<>());
    }

    public int size() {
        return adjacencyList.size();
    }
}
