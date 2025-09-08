package com.spring.data.jpa.exp1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalEntityManagerFactoryBean;

import jakarta.persistence.EntityManagerFactory;

@Configuration
@ComponentScan({"com.spring.data.jpa.exp1"})//it will scan all the java files(if this not there then @component,@Service,@repository will not be executed)
@EnableJpaRepositories("com.spring.data.jpa.exp1")//{} it is required if more than on epackage are present
public class JpaConfig1 {
	
	@Bean
	//we are not using normal persistence to call transaction we define this method
	public JpaTransactionManager transactionManager(EntityManagerFactory entityManagerFactory) {
		JpaTransactionManager t = new JpaTransactionManager();
		t.setEntityManagerFactory(entityManagerFactory);
		return t;
	}
	
	//see the ss for more understanding
	@Bean
	public LocalEntityManagerFactoryBean entityManagerFactory() {
		LocalEntityManagerFactoryBean factoryBean = new LocalEntityManagerFactoryBean();
		factoryBean.setPersistenceUnitName("test1");
		return factoryBean;
	}
}
