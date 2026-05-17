package com.m4.productcrud.controller;

import java.util.List;

//import org.hibernate.engine.spi.Mapping;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.m4.productcrud.entity.Product;
import com.m4.productcrud.entity.ProductRepository;

@Controller
public class ProductController {
	
	@Autowired
	ProductRepository productRepository;

	@GetMapping("/")
public String loadHome() {
		return "home.html";
	}
	
	@GetMapping("/insert")
	public String loadInsert() {
			return "insert.html";
		}
	
	@PostMapping("/insert")
	public String insertRecord(@ModelAttribute Product product, ModelMap map) {
		productRepository.save(product);
		map.put("message"," Record Saved Success");
			return "home.html";
		}
	@GetMapping("/fetch")
	public String fetch(ModelMap map) {
		List<Product> products=productRepository.findAll();
		if(products.isEmpty()) {
			map.put("message","No records present");
			return "home.html";
		}
		map.put("products",products);
		return "fetch.html";
	}
			@GetMapping("/delete")
			public String deleteById(@RequestParam Long id,ModelMap map) {
				productRepository.deleteById(id);
				map.put("message","record deleted successfully");
				return fetch(map);
				
			}
			@GetMapping("/edit")
			public String ediyById(@RequestParam Long id,ModelMap map) {
				Product product=productRepository.findById(id).orElseThrow();
				map.put("product", product);
				return "edit.html";
				
			}
			@PostMapping("/update")
			public String updateRecord(@ModelAttribute Product product,ModelMap map) {
				productRepository.save(product);
				map.put("message", "Record Update success");
				return fetch(map);
			}
}
