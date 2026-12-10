package com.Service;

import com.Entity.Category;
import com.Repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService
{
    @Autowired
    CategoryRepository cresp;

    public String addcategory(Category c)
    {
        cresp.save(c);
        return "category record added";
    }
    public List<Category> findallcategories()
    {
        return cresp.findAll();
    }

}
