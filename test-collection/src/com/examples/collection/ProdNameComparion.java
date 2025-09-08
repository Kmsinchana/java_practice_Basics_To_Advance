package com.examples.collection;

import java.util.Comparator;

public class ProdNameComparion implements Comparator<Product> {

	@Override
	public int compare(Product o1, Product o2) {
		// TODO Auto-generated method stub
		return o1.getProdName().compareTo(o2.getProdName());
	}

}
