package com.demo.coverage;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class TestCalculator {
private Calculator c1 = new Calculator();
   // right click on that project and run as maven install then 
   //target->site->jacoco->index.html(right click)->openwith->web browser
    @Test
	public void intAdd() {
		assertEquals(6,c1.add(2, 4));
	}
    @Test
	public void intSubtractGreater() {
		assertEquals(3, c1.subtract(6, 3));
	}
    @Test
	public void intSubtractLesser() {
		assertEquals(3, c1.subtract(3, 6));
	}
    @Test
    public void intMultiply() {
    	assertEquals(8, c1.multiply(2, 4));
    }
    @Test
    public void intdivide() {
    	assertEquals(2, c1.divide(4, 2));
    }
    
}
