package com.examples.collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.Vector;


public class DemoCollection1 {
public static void main(String[] args) {
//    integerArrayListExample();
//	stringArrayListExample();
	productArrayListExample();
//	integerTreesetExample();
//	prodIntegerTreeSetExample();
//	prodHashTreeSetExample();
	
}
public static void prodHashTreeSetExample() {
	Set<Product> prod = new HashSet<Product>();
	//this line gives error we need to implement compareto() method explcitly
	prod.add(new Product(13,"def",7000));
	prod.add(new Product(11,"xyz",2300));
	prod.add(new Product(12,"abc",8000));
	System.out.println("contain operation : " +prod.contains(new Product(11,"xyz",2300)));
	System.out.println(prod);
}
	public static void prodIntegerTreeSetExample() {
		Set<Product> prod = new TreeSet<Product>();
		//this line gives error we need to implement compareto() method explcitly
		prod.add(new Product(13,"def",7000));
		prod.add(new Product(11,"xyz",2300));
		prod.add(new Product(12,"abc",8000));
//		System.out.println(prod);
	}
	public static void integerTreesetExample() {
		Set<Integer> set = new TreeSet<>();
		//this will use compareTo() method internally used when only integer is used when adding the data 
		//will be 100.comparedTo(200) will check if true it will be added otherwise it will moved to next line
		set.add(100);
		set.add(200);
		set.add(500);
		set.add(400);
		System.out.println(set);
	}
	public static void integerArrayListExample() {
		//list intlist = new arrayList();//not recommended
		List<Integer> intlist = new Vector<Integer>();
		intlist.add(1);
		intlist.add(3);
		intlist.add(10);
		intlist.add(5);
		intlist.add(4);
		//sorting method
		Collections.sort(intlist);	
		Iterator<Integer> iterator = intlist.iterator();
		
//		legacy method 1
		while(iterator.hasNext()) {
			Integer temp = iterator.next();
			//intlist.add(Integer.parseInt("88"));
			System.out.println(temp);
		}
//		for(Integer i :intlist) {
//			System.out.println(i);
//		}
		
//		System.out.println("intlist size:"+intlist.size());
//		System.out.println(intlist);
//		System.out.println("removing the 2nd element " +intlist.remove(1));
//		System.out.println("check weather 5 is there are not " +intlist.contains(5));
//		System.out.println("remove  3 from list " +intlist.remove(Integer.valueOf(3))); // non existing element
//		System.out.println("clearing all the element of file ");
//		intlist.clear();
//		System.out.println(intlist);
	}
	
	public static void stringArrayListExample() {
		List<String> st = new ArrayList<String>();
		st.add("sinchana");
		st.add("varsha");
		st.add("suchi");
		st.add("sanju");
		Iterator<String> iterator = st.iterator();
		//method 1 legacy method
//		while(iterator.hasNext()) {
//			String it = iterator.next();
//			int size = it.length();
//			System.out.println("the number of character in " +it +" is: "+size );
//		}
		//method 2
//		for(String s: st) {
//			System.out.println(s);
//		}
		//method3 
		st.forEach(System.out::println);
//		System.out.println(st.size());
//		System.out.println(st);	
	}
	public static void productArrayListExample() {
		List<Product> prod = new ArrayList<Product>();
		Product p1 = new Product(3,"sinch",2300);
		Product p2 = new Product(2,"abcd",2300);
		Product p3 = new Product(1,"xyz",6000);
		prod.add(p1);
		prod.add(p2);
		prod.add(p3);
		//sorting
		Collections.sort(prod);
		Collections.sort(prod,new ProdNameComparion());
		Iterator<Product> iter = prod.iterator();
		for (Product product : prod) {
			System.out.println(product);
		}
//		while(iter.hasNext()) {
//			Product pt = iter.next();
//			if(pt.getPrice()>=5000) {
//				System.out.println("product code:" +pt.getProdCode());
//				System.out.println("product name: " +pt.getProdName());
//				System.out.println("actuall price: " +pt.getPrice());
//				System.out.println("you get 10% discount " +(pt.getPrice()-(pt.getPrice()*0.1)));
//			}
//			else  {
//				System.out.println("product code:" +pt.getProdCode());
//				System.out.println("product name: " +pt.getProdName());
//				System.out.println("actuall price: " +pt.getPrice());
//				System.out.println("you get 5% discount " +(pt.getPrice()-(pt.getPrice()*0.05)));
//			}
//		}
		
//		System.out.println("the elements of index 0: "	+prod.get(0));
//		//this will work as p1==p1 point to same object reference
//		System.out.println("removing 1st object " +prod.remove(p1));
//		System.out.println("removing the product contains of 3rd object " +prod.contains(p3));
//		//this will  when hashcode and equals method are commeneted not work explanation in notes
//		System.out.println("checkin in differnt method :" +prod.contains(new Product(1,"abcd",2300)));
//		System.out.println("checkin in differnt method :" +prod.remove(new Product(1,"abcd",2300)));
//		System.out.println(prod);
		
	}
}
