package com.cb.cons;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@RestController
@RequestMapping("/api/consumer")
public class NamesListConsumerController {
	
	@Autowired
	RestTemplate template; 
	
	@GetMapping("/names")
	@CircuitBreaker(name="GetNamesBreaker",fallbackMethod="getTempNames")
	//the @circutBreaker annotation creates an object internally called as circute breaker object. the name of the object will be getNameBreaker the GetNamesBreaker object wraps the call to getNames() method of the namesListConsumerController
	//it will count the number of success and failure count to consumer.
	public List<String> getName(){
		String namesControllerPrducerUrl = "http://localhost:8001/api/producer/names";
		String names[] = template.getForObject(namesControllerPrducerUrl, String[].class);
		return Arrays.asList(names);
	}
	
	public List<String> getTempNames(Throwable t){
		return Arrays.asList("temp name1","temp name2","temp name3","temp name 4");
	}
}
