package com.university.ecommerce.service;

import com.university.ecommerce.datastructures.*;
import com.university.ecommerce.model.*;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.util.List;

/**
 * EcommerceService
 * ============================================================
 * This is the "brain" of the project. It keeps ONE instance of
 * each data structure in memory and offers simple methods that
 * the web controller can call.
 *
 * There is NO database. All data lives inside these data
 * structures while the program is running.
 *
 *   HashTable  -> products        (lookup by id)
 *   Stack      -> browsing history (recently viewed)
 *   Queue      -> orders          (process in arrival order)
 *   BST        -> categories      (sorted display + search)
 *   MaxHeap    -> best sellers    (top by sales count)
 *   Graph      -> recommendations (frequently bought together)
 *
 * @Service tells Spring to create one shared object of this
 * class for the whole application (a "singleton").
 */
@Service
public class EcommerceService {

    private final HashTable products = new HashTable();
    private final Stack browsingHistory = new Stack();
    private final Queue orderQueue = new Queue();
    private final BST categories = new BST();
    private final Graph recommendations = new Graph();

    // Counter used to give each new order a unique id.
    private int nextOrderId = 1;

    /**
     * @PostConstruct runs ONCE right after Spring builds this
     * object. We use it to load sample data so the dashboard is
     * not empty when the app starts.
     */
    @PostConstruct
    public void loadSampleData() {
        // ----- Sample products (id, name, category, price, salesCount) -----
        products.add(new Product(1, "Laptop", "Electronics", 1200.00, 50));
        products.add(new Product(2, "Mouse", "Electronics", 25.00, 200));
        products.add(new Product(3, "Keyboard", "Electronics", 45.00, 120));
        products.add(new Product(4, "Monitor", "Electronics", 300.00, 90));
        products.add(new Product(5, "T-Shirt", "Apparel", 20.00, 300));
        products.add(new Product(6, "Novel Book", "Books", 15.00, 80));
        products.add(new Product(7, "Headphones", "Electronics", 150.00, 250));
        products.add(new Product(8, "Coffee Mug", "Home", 10.00, 60));

        // ----- Sample categories (stored in the BST) -----
        categories.add("Electronics");
        categories.add("Apparel");
        categories.add("Books");
        categories.add("Home");

        // ----- Sample recommendation edges (the graph) -----
        recommendations.addRelation("Laptop", "Mouse");
        recommendations.addRelation("Laptop", "Keyboard");
        recommendations.addRelation("Laptop", "Monitor");
        recommendations.addRelation("Mouse", "Keyboard");
        recommendations.addRelation("Headphones", "Laptop");

        // ----- Sample orders (placed into the queue) -----
        placeOrder("Laptop", 1);
        placeOrder("T-Shirt", 2);
        placeOrder("Headphones", 1);
    }

    // ============================================================
    //  PRODUCTS  (HashTable)
    // ============================================================

    public void addProduct(Product product) {
        products.add(product);
        // A new product should also be a node in the graph so it
        // can later receive recommendations.
        recommendations.addProduct(product.getName());
    }

    public Product searchProduct(int id) {
        return products.search(id);
    }

    public boolean deleteProduct(int id) {
        return products.delete(id);
    }

    public List<Product> getAllProducts() {
        return products.getAllProducts();
    }

    // ============================================================
    //  BROWSING HISTORY  (Stack)
    // ============================================================

    /**
     * Called when a user "views" a product. We look the product
     * up in the hash table and push it onto the history stack.
     */
    public Product viewProduct(int id) {
        Product product = products.search(id);
        if (product != null) {
            browsingHistory.push(product);
        }
        return product;
    }

    public List<Product> getBrowsingHistory() {
        return browsingHistory.getHistory();
    }

    // ============================================================
    //  ORDERS  (Queue)
    // ============================================================

    public Order placeOrder(String productName, int quantity) {
        Order order = new Order(nextOrderId, productName, quantity);
        nextOrderId++;
        orderQueue.enqueue(order);

        // Placing an order increases the product's sales count.
        // We find the product by name and bump its salesCount so
        // the Max Heap (best sellers) stays meaningful.
        for (Product p : products.getAllProducts()) {
            if (p.getName().equalsIgnoreCase(productName)) {
                p.setSalesCount(p.getSalesCount() + quantity);
                break;
            }
        }
        return order;
    }

    public Order processNextOrder() {
        Order order = orderQueue.dequeue();
        if (order != null) {
            order.setStatus("Processed");
        }
        return order;
    }

    public List<Order> getPendingOrders() {
        return orderQueue.getPendingOrders();
    }

    // ============================================================
    //  CATEGORIES  (BST)
    // ============================================================

    public void addCategory(String name) {
        categories.add(name);
    }

    public List<String> getSortedCategories() {
        return categories.getSortedCategories();
    }

    public boolean searchCategory(String name) {
        return categories.search(name);
    }

    // ============================================================
    //  BEST SELLERS  (Max Heap)
    // ============================================================

    /**
     * Build a fresh Max Heap from all current products (so the
     * latest sales counts are used) and return the top sellers.
     */
    public List<Product> getTopSellers(int count) {
        MaxHeap heap = new MaxHeap();
        for (Product p : products.getAllProducts()) {
            heap.insert(p);
        }
        return heap.getTopSellers(count);
    }

    // ============================================================
    //  RECOMMENDATIONS  (Graph)
    // ============================================================

    public List<String> getRecommendations(String productName) {
        return recommendations.getRecommendations(productName);
    }

    // ============================================================
    //  DASHBOARD COUNTS
    // ============================================================

    public int getTotalProducts() {
        return products.getSize();
    }

    public int getTotalOrders() {
        return orderQueue.size();
    }

    public int getTotalCategories() {
        return categories.size();
    }
}
