package com.itsqmet.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Size(min = 5, max = 10)
    private String name;

    @Pattern(regexp = "^[0-9]+$")
    private int stock;

    @Pattern(regexp = "^[0-9]+$")
    private double price;

    @Size(min = 1, max = 10)
    private int idCategory;

    public Product() {
    }

    public Product(String name, int stock, double price, int idCategory) {
        this.name = name;
        this.stock = stock;
        this.price = price;
        this.idCategory = idCategory;
    }

    public Product(long id, String name, int stock, double price, int idCategory) {
        this.id = id;
        this.name = name;
        this.stock = stock;
        this.price = price;
        this.idCategory = idCategory;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getStock() {
        return stock;
    }

    public double getPrice() {
        return price;
    }

    public int getIdCategory() {
        return idCategory;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setIdCategory(int idCategory) {
        this.idCategory = idCategory;
    }
}
