package com.threads;

public class HelloThread extends Thread {
	public void run() {
		demo();
	}
	
	public void demo() {
		for(int i=0;i<=100;i++) {
			System.out.println("hello thread is....." +i);
		}
	}
	public static void main(String[] args) {
		HelloThread h1 = new HelloThread();
		h1.start();
		//h1.start(); this will load the code to thread after the code execute it will enter into dead state if we call the dead 
		//thread there will be run time exception(illegalThreadStateException)
		for(int i=0;i<=100;i++) {
			System.out.println("main thread is....." +i);
		}
	}
	//new thread will be created for main code and name of thread is main.
	//when object is created then new thread will be created but does not load the code 
	//then it will go to run method and load the code in run() method (demo method will be loaded)
	//after this it is upto the JVM to execute any one of the two thread present
}
