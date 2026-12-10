package com.Controller;

import com.Entity.Category;
import com.Service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
public class CategoryController
{
    @Autowired
    CategoryService service;
    @PostMapping("/addcategory")
    public String addcategory(@RequestBody Category c)
    {
        return service.addcategory(c);
    }
    @GetMapping("/findallcategories")
    public List<Category> findallcategories()
    {
        return service.findallcategories();
    }

}
