package com.anaclarissi.beststore.controller;

import com.anaclarissi.beststore.model.dto.ProductDto;
import com.anaclarissi.beststore.model.entities.Product;
import com.anaclarissi.beststore.model.services.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductRepository repository;

    @GetMapping({"", "/"})
    public String showProductList(Model model) {

        List<Product> productList = repository.findAll(Sort.by(Sort.Direction.DESC, "id"));
        model.addAttribute("products", productList);
        return "products/index";

    }

    @GetMapping("/create")
    public String showCreatePage(Model model) {

        ProductDto productDto = new ProductDto();
        model.addAttribute("productDto", productDto);
        return "products/CreateProduct";

    }

}
