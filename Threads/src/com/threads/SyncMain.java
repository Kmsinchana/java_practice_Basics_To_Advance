package com.threads;

public class SyncMain {
public static void main(String[] args) {
	PrintMessage p = new PrintMessage();
	printingThread x = new printingThread(p,"hello");
	printingThread y = new printingThread(p,"hi");
	x.start();
	y.start();
}
}
