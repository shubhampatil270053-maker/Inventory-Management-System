package com.Entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Product
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    int productid;
    String name;
    long productcode;
    double quantity;
    String description;
    double minstocklevel;
    String brand;
    double price;
    String image;
    @ManyToOne
            @JoinColumn(name = "categoryid")
     @JsonIgnoreProperties("products")
    Category category;
    @OneToMany(mappedBy = "product")
            @JsonIgnoreProperties("product")
    List<StockTransaction> stocktransactionlist=new ArrayList<>();
    public Product() {
    }

    public int getProductid() {
        return productid;
    }

    public void setProductid(int productid) {
        this.productid = productid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getProductcode() {
        return productcode;
    }

    public void setProductcode(long productcode) {
        this.productcode = productcode;
    }

    public double getQuantity() {
        return quantity;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }


    public double getMinstocklevel() {
        return minstocklevel;
    }

    public void setMinstocklevel(double minstocklevel) {
        this.minstocklevel = minstocklevel;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image)
    {
        this.image = image;
    }

    public Category getCategory()
    {
        return category;
    }

    public void setCategory(Category category)
    {
        this.category = category;
    }
}
