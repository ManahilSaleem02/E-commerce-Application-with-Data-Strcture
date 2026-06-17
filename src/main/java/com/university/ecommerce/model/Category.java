package com.university.ecommerce.model;

/**
 * Category
 * ----------------------------------------------------------
 * Represents a product category, for example "Electronics"
 * or "Books".
 *
 * Categories are stored inside a BINARY SEARCH TREE (BST).
 * The BST keeps them sorted by name, so we can display all
 * categories in alphabetical order using an in-order
 * traversal, and search for a category quickly.
 *
 * For simplicity a Category just has a single field: its name.
 */
public class Category {

    private String name;

    public Category() {
    }

    public Category(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}
