package com.lang;

import java.util.Objects;

public class Product implements Comparable<Product>{
	private int num;
	private String Name;
	Product(){		
	}
	public Product(int num, String name) {
		super();
		this.num = num;
		Name = name;
	}
	public int getNum() {
		return num;
	}
	public void setNum(int num) {
		this.num = num;
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	@Override
	public String toString() {
		return "Product [num=" + num + ", Name=" + Name + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(Name, num);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Product other = (Product) obj; // here the obj is a parent of passing object hence we need a typecasting of object
		return Objects.equals(Name, other.Name) && num == other.num;
	}
	@Override
	public int compareTo(Product o) {
		//logic need to be such a way that if source object is greater than target object it should return true and false vice versa
		//great and less in terms of natural order
		//return 0 when both are same
		return this.num-o.num;
	}
	
}
