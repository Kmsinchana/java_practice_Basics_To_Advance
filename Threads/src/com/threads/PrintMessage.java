package com.threads;

class printingThread extends Thread{
	PrintMessage pm;
	String msg;
	
	public printingThread() {
		
	}
	public printingThread(PrintMessage pm, String msg) {
		this.pm = pm;
		this.msg = msg;
	}
	public void run() {
		pm.print(msg);
	}
}




public class PrintMessage {
   synchronized	public void print(String msg) {
		System.out.print("[");
		try {
		Thread.sleep(500);
		}catch (InterruptedException e) {
			
		}
		System.out.println(msg +"]");
	}
}
