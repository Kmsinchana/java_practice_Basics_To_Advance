package com.examples.collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayCollection {
	public static void main(String[] args) {
		int arr[] = {78,90,80,56};
		Arrays.sort(arr);
		for(int i=0; i<arr.length;i++) {
		System.out.println(arr[i]);
		}
		
		List<Integer> lt = Arrays.asList(3,90,76,99,65);
		System.out.println(lt);
	}
}
