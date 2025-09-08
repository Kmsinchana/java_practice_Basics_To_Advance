package com.threads;

public class ThreadRunnable implements Runnable {

	@Override
	public void run() {
		demo();
	}
	public void demo() {
		for(int i=0;i<=100;i++) {
			System.out.println("demo thread is....." +i);
		}
	}
	public static void main(String[] args) {
		ThreadRunnable r = new ThreadRunnable();
		Thread x = new Thread(r);
		x.start();//it will internally call r.run() method
		for(int i=0;i<=100;i++) {
			System.out.println("main thread is....." +i);
		}
	}

}
