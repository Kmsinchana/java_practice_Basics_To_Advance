package com.supreme.xml.ex1;

import org.springframework.context.annotation.Bean;

public class CircleConfig2 {
	@Bean
	public Circle solidCircle() {
		return new SolidCircle();
	}
}
