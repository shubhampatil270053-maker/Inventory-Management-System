package com.Entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Category
{
    @Id
            @GeneratedValue(strategy = GenerationType.IDENTITY)
    int categoryid;
    String categoryname;
    @OneToMany(mappedBy = "category",cascade =CascadeType.ALL,orphanRemoval = true)
     @JsonIgnoreProperties("category")

    List<Product> products=new ArrayList<>();

    public Category() {
    }

    public int getCategoryid() {
        return categoryid;
    }

    public void setCategoryid(int categoryid) {
        this.categoryid = categoryid;
    }

    public String getCategoryname() {
        return categoryname;
    }

    public void setCategoryname(String categoryname) {
        this.categoryname = categoryname;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }
}
