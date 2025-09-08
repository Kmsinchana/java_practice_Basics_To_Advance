package com.boot.product.rest.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.boot.product.rest.dvo.Product;
import com.boot.product.rest.service.ProductService;

@RestController   //@Controller+ @ResponseBody
@RequestMapping("/api/v1/products")
public class ProductController {
	
	@Autowired
	private ProductService service;
	
	//@RequestMapping(method = RequestMethod.GET)previously used syntax
	//GetMapping(consumes = {"application/json","application/xml"} // which type of data it consumes amd there is a produces which show what kind of data it can produce
	//GetMapping(path/value = {"/hell","/product101"} only this url can access this http://localhost:portnumber/api/v1/products/hell
	@GetMapping  //http://localhost:portnumber/api/v1/products
	public List<Product> findAll(){
		return service.findAll();
	}
	
	@PostMapping
	public Product add(@RequestBody Product product) { //@RequestBody it is used to convert the input input java program
		return service.save(product);
	}
	
	@PutMapping
	public Product update(Product product) {
		return service.save(product);
	}
	
//	@DeleteMapping("/{prodId}")
//	public void delete(@PathVariable("prodId")int prodId) {
//		service.deleteById(prodId);
//	}
	
	@DeleteMapping("/{prodId}")
	public void delete(@PathVariable int prodId) { //if both name are same no need to mention the parameter
		service.deleteById(prodId);
	}
	
	@GetMapping("/{prodId}")
	public Product findById(@PathVariable int prodId) {
		return service.findById(prodId);
	}
}
//@Controller does the following internally
//it extends the ProductController class with one of the spring MVC in built classes
//e.g. AbstractController like ProductController extends AbstractController(super class)
//it generate <bean> tag or @bean method for declaring the object of ProductController class as a bean in the spring ApplicationContext


//@ResponceBody Converting this into HTTP message

//all the spring boot application includes server instance(like tomcat inbuilt)
//by default the spring boot port number is 8080.
