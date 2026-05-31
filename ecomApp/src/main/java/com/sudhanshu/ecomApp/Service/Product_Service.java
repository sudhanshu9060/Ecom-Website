package com.sudhanshu.ecomApp.Service;

import com.sudhanshu.ecomApp.Model.Product;
import com.sudhanshu.ecomApp.Repo.Product_Repo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Product_Service {

    @Autowired
    private Product_Repo repo;
    public List<Product> getAllProducts() {


        return repo.findAll();

    }

    public Product getProductById(int id) {
        return repo.findById(id).get();
    }
}
