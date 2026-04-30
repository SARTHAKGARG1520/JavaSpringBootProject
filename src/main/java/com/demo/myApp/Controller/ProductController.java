package com.demo.myApp.Controller;

import com.demo.myApp.Models.Product;
import com.demo.myApp.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {

    @Autowired
    ProductService service;

    @RequestMapping("/getProducts")
    public List<Product> getProduct(){
        return service.getProducts();
    }
@RequestMapping("/getProducts/{prodId}")
    public Product getProductById(@PathVariable int prodId){
        return service.getProductById(prodId);
    }
    @PostMapping("/addProducts")
    public Product addProduct(@RequestBody Product prod){
       return service.addProduct(prod);
    }
    @PutMapping("/updateProducts")
    public Product updateProduct(@RequestBody Product prod){
        return service.updateProduct(prod);
    }
    @DeleteMapping("/deleteProduct/{prodId}")
    public void deleteProduct(@PathVariable int prodId){
         service.deleteProduct(prodId);
    }
}
