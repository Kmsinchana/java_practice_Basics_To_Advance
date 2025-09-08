package com.streams;

import java.util.DoubleSummaryStatistics;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ProductStreamName1 {
public static void main(String[] args) {
	//foreachDemo();
//	findAndCollect();
//	findByPriceGreaterThan();
//	findByCatergory();
//	increasePriceForMobileBy100AndPrint();
//	findProductWithMaxPrice();
//	sortByProdName();
	priceSummery();
}
public static void priceSummery() {
	//summarizingdouble consists of all method will give averarage,sum etc similar to group by
	DoubleSummaryStatistics sts = ProductData.prodList.stream()
			.collect(Collectors.summarizingDouble(ProductDump::getPrice));
	System.out.println("Average : "+sts.getAverage());
	System.out.println("Max :" +sts.getMax());
	System.out.println("into string" +sts.toString());
	
}
public static void findProductWithMaxPrice() {
	ProductData.prodList.stream()
	           .max((p1,p2)->p1.getPrice()-p2.getPrice())
	           .ifPresent(System.out::println);
}
public static void sortByProdName() {
	ProductData.prodList.stream()
    .sorted((p1,p2)->p1.getProdName().compareTo(p2.getProdName()))
    .forEach(System.out::println);
}
public static void increasePriceForMobileBy100AndPrint() {
	ProductData.prodList.stream()
				.filter(p->p.getCategory().equals("Mobile phones"))
//				.map(p->{
//					ProductDump temp= new ProductDump();
//					temp.setProdCode(p.getProdCode());
//					temp.setCategory(p.getCategory());
//					temp.setPrice(p.getPrice());
//					temp.setProdName(p.getProdName());
//					temp.setQoh(p.getQoh());
//					return temp;
//				})
				//or simple ways
				.map(p->{
					p.setPrice(p.getPrice()+100);//here we cannot use p.getPrice()+100
					return p;
				}).forEach(System.out::println);;
}
public static void findByCatergory() {
	ProductData.prodList.stream()
			   .filter(p->p.getCategory().equals("apparels"))	//we should try to use .equals instead of == 
			   .collect(Collectors.toList())
			   .forEach(System.out::println);
}
public static void findByPriceGreaterThan() {
	ProductData.prodList.stream()
	           .filter(p->p.getPrice()>500)
	           .collect(Collectors.toList())
	           .forEach(System.out::println);
}
public static void findAndCollect() {
	//creating an array of productCodes
	Integer productCode[] = {101,105,106,202,205,206};
//	Stream.of(productCode)
//	       .map(prodCode->new ProductData().findProduct(prodCode));
	//same as above also map function used to filter the product based on productcode
	Stream.of(productCode)
		  .map(ProductData::findProduct)
		  .collect(Collectors.toList())
		  .forEach(System.out::println);
	
}
public static void foreachDemo() {
	ProductData.prodList.stream().forEach(System.out::println);
}
}
