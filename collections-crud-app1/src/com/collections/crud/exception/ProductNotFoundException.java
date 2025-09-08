package com.collections.crud.exception;

public class ProductNotFoundException extends Exception{
	private int prodCode;
	ProductNotFoundException(){
		
	}
	public ProductNotFoundException(int prodCode) {
		super();
		this.prodCode = prodCode;
	}
	@Override
	public String toString() {
		return "ProductNotFoundException [prodCode=" + prodCode + "]";
	}
	
}
