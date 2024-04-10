package com.example.demo.controllers;

import com.example.demo.domain.Product;
import com.example.demo.repositories.ProductRepository;
import com.example.demo.service.ProductService;
import com.example.demo.service.ProductServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class BuyProductController {

    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private ApplicationContext context;

@GetMapping("/buyProduct")
    private String buyProduct(@RequestParam("productID") int theId, Model theModel){
    ProductService productService = context.getBean(ProductServiceImpl.class);
    Product product2=productService.findById(theId);
    if(product2.getInv() == 0){
        return "inventorylowinstock";
    }
    product2.setInv(product2.getInv()-1);
    productService.save(product2);

    return "confirmationbuyproduct";

}
}
