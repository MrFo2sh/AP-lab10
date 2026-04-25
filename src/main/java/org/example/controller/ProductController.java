package org.example.controller;

import org.example.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/products")
public class ProductController {
    private ProductService prodServ;

    ProductController(ProductService prodServ){
        this.prodServ = prodServ;
    }


    @GetMapping("/")
    String viewAllProducts(Model model){
        model.addAttribute("allProducts", prodServ.getAllProducts());
        return "products";
    }

}
