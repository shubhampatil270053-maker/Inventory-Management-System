package com.Repository;

import com.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer>
{
    //find product by name
    public List<Product> findByName(String name);
    //find product by brand
    public List<Product> findByBrand(String brand);
    //find product by product code
    public Product findByProductcode(long productcode);
    //find product by categoryid


    @Query(value = "select * from product where quantity=0",nativeQuery = true)
    public List<Product>findoutofstock();

    @Query(value = "select * from product where quantity>0 and quantity<=minstocklevel",nativeQuery = true)
    public List<Product>findlostock();

    @Query(value = "select * from product where quantity>minstocklevel",nativeQuery = true)
    public List<Product>findavaliblity();






}
