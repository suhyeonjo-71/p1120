package com.example.p1120;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;

@ServletComponentScan  // 필터 인식하기 위함(@Webfilter 등록) 
@SpringBootApplication // spring bean(@Controller, Mapper, Service, Component, Autowire... 모든 객체) 등록
public class P1120Application {

	public static void main(String[] args) {
		SpringApplication.run(P1120Application.class, args);
	}

}
