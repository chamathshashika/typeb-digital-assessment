package com.typeb.assessment.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.typeb.assessment.dto.HelloWorldResponseDTO;
import com.typeb.assessment.service.HelloWorldService;

@RestController
//@RequestMapping("/hello-world")
public class HelloWorldController {

	@Autowired
	private HelloWorldService helloWorldService;

	@GetMapping("/hello-world")
	public HelloWorldResponseDTO getName(@RequestParam(required = false) String name) {

		return helloWorldService.getHelloMessage(name);

	}

}
