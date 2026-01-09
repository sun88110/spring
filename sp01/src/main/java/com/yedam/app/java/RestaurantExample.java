package com.yedam.app.java;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class RestaurantExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ApplicationContext ctx =
				new AnnotationConfigApplicationContext(JavaConfig.class);
		Restaurant res = ctx.getBean(Restaurant.class);
		res.run();
	}

}
