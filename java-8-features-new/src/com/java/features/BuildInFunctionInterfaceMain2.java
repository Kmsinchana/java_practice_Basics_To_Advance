package com.java.features;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class BuildInFunctionInterfaceMain2 {
public static void main(String[] args) {
	productFunction(p ->p.getProdPrice());
	productPredicate(p ->p.getProdPrice()>5000);
	productSupllier(()-> new Product(555,"apple",60000));
	productConsumer(p-> {System.out.println(p.getProdCode());System.out.println(p.getProdName().toUpperCase());System.out.println( p.getProdPrice()+1000);});
}
public static void productFunction(Function<Product,Integer> p) {
	Integer prod = p.apply(new Product(1,"samsung",60000));
	System.out.println("product price is :" +prod);
}
public static void productPredicate(Predicate<Product> p) {
	boolean testing = p.test(new Product(1,"samsung",60000) );
	System.out.println(testing);
}
public static void productSupllier(Supplier<Product> p) {
	Product prod = p.get();
	System.out.println(prod);
}
public static void productConsumer(Consumer<Product> c) {
	 c.accept(new Product(1,"samsung",60000));
}
}
