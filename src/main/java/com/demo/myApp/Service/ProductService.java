package com.demo.myApp.Service;

import com.demo.myApp.Models.Product;
import com.demo.myApp.Repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    ProductRepo repo;
    public List<Product> getProducts(){
        return repo.findAll();
    }
    public Product getProductById(int prodId){
       return repo.findById(prodId).orElse(new Product());
    }
    public Product addProduct(Product prod){
         repo.save(prod);
        return prod;
    }
    public Product updateProduct(Product prod){
        repo.save(prod);
        return prod;
    }
    public void deleteProduct(int prodId){
       repo.deleteById(prodId);
    }
}
