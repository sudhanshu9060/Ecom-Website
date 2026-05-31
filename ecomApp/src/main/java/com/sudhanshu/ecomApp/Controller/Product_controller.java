package com.sudhanshu.ecomApp.Controller;

import com.sudhanshu.ecomApp.Model.Product;
import com.sudhanshu.ecomApp.Service.Product_Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin
@RestController
@RequestMapping("/api")
public class Product_controller {
    @Autowired
    private Product_Service service;

    @RequestMapping("/")
    public  String Greet()
    {
        return "Hello world";
    }

    @GetMapping("/products")
    public List<Product>getAllProducts()
   {
       return service.getAllProducts();
   }

    @GetMapping("/product/{id}")
    public Product getProductById(@PathVariable int id) {
        return service.getProductById(id);
    }
}
