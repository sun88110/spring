package com.yedam.app.upload.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer{
	@Value("${file.upload.path}")
	private String uploadPath;
	
	//리소스 핸들링
	@Override
	public void addResourceHandlers(ResourceHandlerRegistry registry) {
	registry.addResourceHandler("/images/**") //URI /**는 하위경로도 같이 메소드하겟단 뜻;
			.addResourceLocations("file:///"+uploadPath, ""); //Location 우분투는 2개 
	}
	
}
