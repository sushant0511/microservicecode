package com.example.microservice;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class ProductControoller {

	@Autowired
	ProductService service;
	
	@RequestMapping("/show")
	public String callWebPage() {
		
		List<Product> list=service.fetchData();
		for(Product p:list)
		{
			System.out.println(p.getId()+" "+p.getName());
		}
		
		
		
		return "index";
	}
	
}
