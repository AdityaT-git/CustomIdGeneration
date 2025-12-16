package com.jsp.customorderid;

import java.util.ArrayList;
import java.util.Arrays;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.jsp.customorderid.entity.Order;
import com.jsp.customorderid.repository.OrderRepo;

@SpringBootApplication
public class CustomIdOrderGenApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext run = SpringApplication.run(CustomIdOrderGenApplication.class, args);
		OrderRepo repo = run.getBean(OrderRepo.class);
		
		Order o1 = new Order(125000, "Iphone 18");
		repo.save(o1);
		//		Order o2 = new Order(110000, "Iphone 15");
//		Order o3 = new Order(80000, "Iphone 14");
//		Order o4 = new Order(90000, "Iphone 13");
//		Order o5 = new Order(120000, "Iphone 17");
//		ArrayList list = new ArrayList(Arrays.asList(o1,o2,o3,o4,o5));
//		repo.saveAll(list);
	}

}
