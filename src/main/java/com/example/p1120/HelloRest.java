package com.example.p1120;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloRest {
	@GetMapping("/rest/nameList")
	public List<String> hello() {
		List<String> nameList = new ArrayList<>();
		nameList.add("정용이");
		nameList.add("원석이");
		nameList.add("주훈이");
		return nameList; //JSON문자열로 반환
	}
}
