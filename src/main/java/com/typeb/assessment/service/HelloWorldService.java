package com.typeb.assessment.service;

import org.springframework.stereotype.Service;

import com.typeb.assessment.dto.HelloWorldResponseDTO;
import com.typeb.assessment.exception.InvalidInputExeption;

@Service
public class HelloWorldService {

	public HelloWorldResponseDTO getHelloMessage(String name) {

		if (name == null || name.trim().isEmpty()) {
			throw new InvalidInputExeption("Invalid Input");
		}

		char firstChar = name.toUpperCase().charAt(0);

		if (firstChar >= 'A' && firstChar <= 'M') {

			return new HelloWorldResponseDTO("Hello " + name);

		}

		throw new InvalidInputExeption("Invalid Input");

	}

}
