package com.productmanagement.model;

import java.time.Instant;

public class Product {
    private int id;
    private String name;
    private Instant DateTime;
    private Category category;

    public Product(int id, String name, Instant DateTime, Category category) {
        this.id = id;
        this.name = name;
        this.DateTime = DateTime;
        this.category = category;
    }

    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public Instant getDateTime() {
        return DateTime;
    }
    public Category getCategory() {
        return category;
    }

    public String getCategoryName() {
        if (category != null) {
            return category.getName();
        }
        return null;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", DateTime=" + DateTime +
                ", category=" + (category != null ? category.getName() : "null") +
                '}';
    }
}
