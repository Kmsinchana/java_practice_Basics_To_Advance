package com.java8.feature;
@FunctionalInterface // this will restrict user from adding more abstract method
public interface Greet {
	public abstract void wish(String name);
}
