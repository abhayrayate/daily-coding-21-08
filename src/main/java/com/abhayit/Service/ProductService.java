package com.abhayit.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.abhayit.Dao.Product;
import com.abhayit.Repository.ProductRepository;

@Service
public class ProductService {

	@Autowired
	private ProductRepository Productrepo;
	
	public void meth1()
	{
		
		Product p= new Product();
//		p.setProductId(101); //yachya jagi @generateValue annotation use kla  entity class mdhe mnje automatic primary key generate hoil
		p.setProductName("Keyboard");
		p.setProductPrice(200.10);
		
		Productrepo.save(p);
		
		System.out.println("Product Inserted");
	}
	
	
}
