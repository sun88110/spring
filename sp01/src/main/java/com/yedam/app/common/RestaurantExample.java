package com.yedam.app.common;

import com.yedam.app.xml.Chef;
import com.yedam.app.xml.Restaurant;

public class RestaurantExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Chef chef = new Chef();
		//생성자
		Restaurant res = new Restaurant(chef);
		res.run();
		
		//세터
		Restaurant sec = new  Restaurant();
		sec.setChef(chef);
		res.run();
	}

}
