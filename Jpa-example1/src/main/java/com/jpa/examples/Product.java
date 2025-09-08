package com.jpa.examples;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity //object of product class
@Table(name = "product_tbl")
public class Product {
    
    @Id // this annotation marks the prodCode as a column which will be mapped to prodcode PK column in the db table
    @GeneratedValue(strategy = GenerationType.AUTO)//it is used to mention how unique id should be generated we need to mention(stratergy for that)
    private int prodCode;

    @Column
    private String prodName;

    @Column
    private double price;

    // Default constructor
    public Product() {
        super();
    }

    // Parameterized constructor
    public Product(int prodCode, String prodName, double price) {
        this.prodCode = prodCode;
        this.prodName = prodName;
        this.price = price;
    }

    // Getters and setters
    public int getProdCode() {
        return prodCode;
    }

    public void setProdCode(int prodCode) {
        this.prodCode = prodCode;
    }

    public String getProdName() {
        return prodName;
    }

    public void setProdName(String prodName) {
        this.prodName = prodName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
