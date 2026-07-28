package com.tutorial.apidemo.Spring.Boot.Tutorial.models;

import jakarta.persistence.*;

import java.util.Calendar;

@Entity
@Table(name = "tblProduct")
public class Product {
    //this is "primary key"
    @Id
//    @GeneratedValue(strategy = GenerationType.AUTO) // auto-increment
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // you can also use "sequence" ~ để tạo ra quy tắc generate id filed
    @SequenceGenerator(
            name = "product_sequence",
            sequenceName = "product_sequence",
            allocationSize = 2 // increment by 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "product_sequence"
    )
    private Long id;

    //validate = constrait
    @Column(nullable = false, unique = true, length = 300)
    private String productName;

    @Column(name = "product_year")
    private int year;
    private Double price;
    private String url;

    public Product() {
    }
    //calculated field = transient
    @Transient
    private int age; // age is calculated from "year"

    public int getAge() {
        return Calendar.getInstance().get(Calendar.YEAR) - year;
    }

    public Product(String productName, int year, Double price, String url) {
        this.productName = productName;
        this.year = year;
        this.price = price;
        this.url = url;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", productName='" + productName + '\'' +
                ", year=" + year +
                ", price=" + price +
                ", url='" + url + '\'' +
                '}';
    }


    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
