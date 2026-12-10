package com.Service;

import com.Entity.Product;
import com.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService
{
    @Autowired
    ProductRepository presp;
    //add single product
    public String addproduct(Product p)
    {

        presp.save(p);
        return  "Product record added sucessfully";
    }

    public List<Product> findallproduct()
    {
        return presp.findAll();
    }
    public Product findproductbyid(int productid)
    {
        return presp.findById(productid).orElse(null);
    }

    public String deletebyid(int productid)
    {
        if(presp.existsById(productid))
        {
            presp.deleteById(productid);
            return "product record delete sucessfully";
        }
        else {
            return "No matching record found for given productid";
        }
    }

    public String updatebyid(int productid,Product newprod)
    {
        Product existingprod=presp.findById(productid).orElse(null);
        if(existingprod==null)
        {
            return "No matching record found for given productid";
        }
        if(newprod.getName()!=null)
        {
            existingprod.setName(newprod.getName());
        }
        if(newprod.getBrand()!=null)
        {
            existingprod.setDescription(newprod.getDescription());
        }

        if(newprod.getMinstocklevel()!=0.0)
        {
            existingprod.setMinstocklevel(newprod.getMinstocklevel());
        }
        if(newprod.getPrice()!=0.0)
        {
            existingprod.setPrice(newprod.getPrice());
        }
        if(newprod.getQuantity()!=0.0)
        {
            existingprod.setQuantity(newprod.getQuantity());
        }
        if(newprod.getImage()!=null)
        {
            existingprod.setImage(newprod.getImage());
        }
        presp.save(existingprod);
        return "Product record updated";


    }

    public List<Product>findbyname(String name)
    {
        return presp.findByName(name);
    }

    public List<Product>findbybrand(String brand)
    {
        return presp.findByBrand(brand);
    }

    public Product findbyproductcode(long productcode)
    {
        return presp.findByProductcode(productcode);
    }

    public List<Product>findoutofstock()
    {
        return presp.findoutofstock();
    }

    public List<Product>findlostock()
    {
        return presp.findlostock();
    }

    public List<Product>findavaliblity()
    {
        return presp.findavaliblity();
    }










}
