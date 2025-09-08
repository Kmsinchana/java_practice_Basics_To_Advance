package com.streams;

import java.util.Arrays;
import java.util.List;
public class ProductData {
public static List<ProductDump> prodList = Arrays.asList(
		new ProductDump(101,"IPhone",2000,10,"Mobile phones"),
		 new ProductDump(102,"S25",1900,12,"Mobile phones"),
		 new ProductDump(103,"smart watch",200,25,"gadgets"),
		 new ProductDump(104,"Google nest mini",90,20,"gadgets"),
		 new ProductDump(105,"Jeans",30,100,"apparels"),
		 new ProductDump(106,"T-Shirt",20,80,"apparels"),
		 new ProductDump(107,"pencil box",20,	100,"stationary"),
		 new ProductDump(108,"Erasers",5,60,"stationary")
		);
public List<ProductDump> getAllProduct(){
	return this.prodList;
}
public static ProductDump findProduct(int prodCode) {
	return prodList.stream()
			.filter(p->p.getProdCode()==prodCode)
			.findFirst()
			.orElse(new ProductDump(111,"temp Product",0,0,"temp category"));
}

}
