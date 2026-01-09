package com.yedam.app.common;

import com.yedam.app.xml.LGTV;
import com.yedam.app.xml.TV;

public class TVExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("일반적인 방식");
		//TV tv = new SamsunTV();
		TV tv = new LGTV();
		tv.powerOn();
		tv.volumeUp();
		tv.powerOff();
	}

}
