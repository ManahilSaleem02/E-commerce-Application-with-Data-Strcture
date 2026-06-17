package com.university.ecommerce.controller;

import com.university.ecommerce.model.Order;
import com.university.ecommerce.model.Product;
import com.university.ecommerce.service.EcommerceService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * ApiController
 * ============================================================
 * This class connects the website (HTML/JavaScript) to our
 * data structures. Each method below is a simple URL that the
 * browser can call. The methods return plain Java objects which
 * Spring automatically turns into JSON.
 *
 *   @RestController  -> this class handles web requests and
 *                       returns data (JSON), not web pages.
 *   @RequestMapping  -> every URL here starts with /api
 *
 * The frontend (app.js) calls these endpoints using fetch().
 */
@RestController
@RequestMapping("/api")
public class ApiController {

    private final EcommerceService service;

    // Spring automatically passes in the shared service object.
    public ApiController(EcommerceService service) {
        this.service = service;
    }

    // ---------- DASHBOARD ----------

    @GetMapping("/dashboard")
    public Map<String, Object> dashboard() {
        Map<String, Object> data = new HashMap<>();
        data.put("totalProducts", service.getTotalProducts());
        data.put("totalOrders", service.getTotalOrders());
        data.put("totalCategories", service.getTotalCategories());
        data.put("recentOrders", service.getPendingOrders());
        data.put("recentlyViewed", service.getBrowsingHistory());
        data.put("topSellers", service.getTopSellers(5));
        return data;
    }

    // ---------- PRODUCTS (Hash Table) ----------

    @GetMapping("/products")
    public List<Product> getProducts() {
        return service.getAllProducts();
    }

    @PostMapping("/products")
    public Product addProduct(@RequestBody Product product) {
        service.addProduct(product);
        return product;
    }

    @GetMapping("/products/search/{id}")
    public Product searchProduct(@PathVariable int id) {
        return service.searchProduct(id); // null if not found
    }

    @DeleteMapping("/products/{id}")
    public Map<String, Object> deleteProduct(@PathVariable int id) {
        boolean removed = service.deleteProduct(id);
        Map<String, Object> result = new HashMap<>();
        result.put("deleted", removed);
        return result;
    }

    // "View" a product -> pushes it onto the browsing history stack
    @GetMapping("/products/view/{id}")
    public Product viewProduct(@PathVariable int id) {
        return service.viewProduct(id);
    }

    // ---------- CATEGORIES (BST) ----------

    @GetMapping("/categories")
    public List<String> getCategories() {
        return service.getSortedCategories(); // sorted via in-order traversal
    }

    @PostMapping("/categories")
    public List<String> addCategory(@RequestBody Map<String, String> body) {
        service.addCategory(body.get("name"));
        return service.getSortedCategories();
    }

    // ---------- ORDERS (Queue) ----------

    @GetMapping("/orders")
    public List<Order> getOrders() {
        return service.getPendingOrders();
    }

    @PostMapping("/orders")
    public Order placeOrder(@RequestBody Map<String, Object> body) {
        String productName = (String) body.get("productName");
        int quantity = (int) body.get("quantity");
        return service.placeOrder(productName, quantity);
    }

    @PostMapping("/orders/process")
    public Order processNextOrder() {
        return service.processNextOrder(); // null if queue is empty
    }

    // ---------- RECOMMENDATIONS (Graph) ----------

    @GetMapping("/recommendations/{productName}")
    public List<String> getRecommendations(@PathVariable String productName) {
        return service.getRecommendations(productName);
    }
}
