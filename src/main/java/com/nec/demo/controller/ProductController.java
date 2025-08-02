package com.nec.demo.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.nec.demo.entity.Product;
import com.nec.demo.service.ProductService;

@Controller
public class ProductController {
	@Autowired
	private ProductService service;
	
	@GetMapping("/")
	public String viewHomePage(Model model) {
		model.addAttribute("Products",service.getAll());
		return "index";		
	}
	
	@GetMapping("/addProductForm")
	public String addProductForm(Model model) {
		Product p=new Product(null, null, 0, 0);
		model.addAttribute("addproduct",p);
		return "add_product";
		
	}
	@PostMapping("/saveProduct")
	public String saveProduct(@ModelAttribute("prod") Product prod) {
		service.saveProduct(prod);
		return "redirect:/";
		
	}
	@GetMapping("/showFormForUpdate/{id}")
	public String showFormForUpdate(@PathVariable Long id, Model model) {
		Product p=service.getProductById(id);
		model.addAttribute("updateProduct",p);
		return "update_product";
	}
	@GetMapping("/deleteProduct/{id}")
	public String deleteProduct(@PathVariable Long id) {
		service.deleteProductById(id);
		return "redirect:/";
	}
	

}
