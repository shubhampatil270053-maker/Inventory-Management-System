package com.Controller;

import com.Entity.Product;
import com.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
public class ProductController
{
    @Autowired
    ProductService service;
    @PostMapping("/addproduct")
    public String addprod(@RequestBody Product p)
    {
        return service.addproduct(p);
    }
    @GetMapping("/findallprod")
    public List<Product>findallprod()
    {
        return service.findallproduct();
    }
    @GetMapping("/findbyproduct")
    public Product findbyproductid(@RequestParam int productid)
    {
        return service.findproductbyid(productid);
    }
    @DeleteMapping("/deletebyid")
    public String deletbyid(@RequestParam int productid,Product newprod)
    {
        return service.deletebyid(productid);
    }
    @PatchMapping("/updatebyid")
    public String updatebyid(@RequestParam int productid, @RequestBody Product newprod)
    {
        return service.updatebyid(productid,newprod);
    }
    @GetMapping("/findbyname")
    public List<Product> findbyname(@RequestParam String name)
    {
        return service.findbyname(name);
    }
    @GetMapping("/findbybrand")
    public List<Product>findbybrand(@RequestParam String brand)
    {
        return service.findbybrand(brand);
    }
    //find product by product code
    @GetMapping("/findbyproductcode")
    public Product findbyproductcode(@RequestParam long productcode) {
        return service.findbyproductcode(productcode);
    }

    @GetMapping("/findoutofstock")
    public  List<Product>findoutofstock()
    {
        return service.findoutofstock();
    }

    @GetMapping("/findlostock")
    public  List<Product>findlostock()
    {
        return service.findlostock();
    }

    @GetMapping("/findavaliblity")
    public  List<Product>findavaliblity()
    {
        return service.findavaliblity();
    }









}
