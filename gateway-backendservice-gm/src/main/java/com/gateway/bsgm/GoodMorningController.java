package com.gateway.bsgm;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GoodMorningController {
	
	@GetMapping("/gm") // this should match with the yml file in api-gateway
	public String goodMorning() {
		return "Good morning";
	}
}
