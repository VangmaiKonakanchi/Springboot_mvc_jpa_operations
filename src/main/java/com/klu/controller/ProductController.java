package com.klu.controller;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.klu.entity.Product;
import com.klu.service.ProductService;
@RestController
@RequestMapping("/products")
public class ProductController 
{

    private final ProductService service;

    public ProductController(ProductService service) 
    {
        this.service = service;
    }

    //  BASIC findBy
    @GetMapping("/category/{category}")
    public List<Product> byCategory(@PathVariable String category) 
    {
        return service.getByCategory(category);
    }

    @GetMapping("/name/{name}")
    public Product byName(@PathVariable String name) 
    {
        return service.getByName(name);
    }

    //  And 

    @GetMapping("/category/{category}/price/{price}")
    public List<Product> byCategoryAndPrice(@PathVariable String category,@PathVariable double price) 
    {
        return service.getByCategoryAndPriceGreaterThan(category, price);
    }

    //  Or

    @GetMapping("/or")
    public List<Product> byCategoryOrName(@RequestParam String category,@RequestParam String name) 
    {
        return service.getByCategoryOrName(category, name);
    }

    //  Between 

    @GetMapping("/between")
    public List<Product> byPriceBetween(@RequestParam double min,@RequestParam double max) 
    {
        return service.getByPriceBetween(min, max);
    }

    //  Like 

    @GetMapping("/search")
    public List<Product> search(@RequestParam String keyword) 
    {
        return service.getByNameLike(keyword);
    }

    //  GreaterThan 

    @GetMapping("/greater/{price}")
    public List<Product> greaterThan(@PathVariable double price) 
    {
        return service.getByPriceGreaterThan(price);
    }

    //  countBy 

    @GetMapping("/count/{category}")
    public long count(@PathVariable String category) 
    {
        return service.countByCategory(category);
    }

    //  existsBy 

    @GetMapping("/exists/{name}")
    public boolean exists(@PathVariable String name) 
    {
        return service.existsByName(name);
    }

    //  deleteBy 

    @DeleteMapping("/delete/{name}")
    public String delete(@PathVariable String name) 
    {
        service.deleteByName(name);
        return "Product deleted successfully";
    }

    //  JPQL Sorting 

    @GetMapping("/sorted")
    public List<Product> sorted() 
    {
        return service.sortByPrice();
    }
}