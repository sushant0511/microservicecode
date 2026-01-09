package com.example.microservice;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

	@Autowired
	ProductRepo repo;
	
	
	public List<Product> fetchData()
	{
		return repo.findAll();
		
		
		
		
	}
	
	
	
	
	
	
	
}
