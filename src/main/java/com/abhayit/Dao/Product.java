package com.abhayit.Dao;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;

@Entity
public class Product {

	@Id                        //Wrapperclasses Use kle pje apn dont use primitive types 
	@SequenceGenerator(name = "pk_seq" ,sequenceName = "pid_seq",allocationSize = 1)
	@GeneratedValue(strategy =GenerationType.SEQUENCE,generator ="pk_seq")
	private Integer productId;
	private String productName;
	private Double productPrice;
	
	public Product() {
	
		// TODO Auto-generated constructor stub
	}

	public Product(int productId, String productName, double productPrice) {
		super();
		this.productId = productId;
		this.productName = productName;
		this.productPrice = productPrice;
	}

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public double getProductPrice() {
		return productPrice;
	}

	public void setProductPrice(double productPrice) {
		this.productPrice = productPrice;
	}
	
	
	
}
