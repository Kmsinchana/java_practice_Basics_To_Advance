package com.threads;

public class SleepDemo {
public static void main(String[] args) {
	for(int i=1;i<5;i++) {
		System.out.println("thread:");
		try {
			Thread.sleep(10000);
		}catch (InterruptedException e) {
			// TODO: handle exception
		}
	}
}
}
