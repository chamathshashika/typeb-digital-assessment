package com.typeb.assessment.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.typeb.assessment.dto.HelloWorldResponseDTO;
import com.typeb.assessment.exception.InvalidInputExeption;

public class HelloWorldServiceTest {

	private HelloWorldService helloWorldService;

	@BeforeEach
	void setUp() {
		helloWorldService = new HelloWorldService();
	}

	@Test
	void validUpplerCaseNameAtoM() {
		HelloWorldResponseDTO res = helloWorldService.getHelloMessage("Alice");

		assertNotNull(res);
		assertEquals("Hello Alice", res.getMessage());
	}

	@Test
	void validLowerCaseNameAtoM() {
		HelloWorldResponseDTO res = helloWorldService.getHelloMessage("henry");

		assertNotNull(res);
		assertEquals("Hello henry", res.getMessage());
	}

	@Test
	void invalidUpplerCaseNameNtoZ() {
		InvalidInputExeption ex = assertThrows(InvalidInputExeption.class,
				() -> helloWorldService.getHelloMessage("Poul"));

		assertEquals("Invalid Input", ex.getMessage());
	}

	@Test
	void invalidLowerCaseNameNtoZ() {
		InvalidInputExeption ex = assertThrows(InvalidInputExeption.class,
				() -> helloWorldService.getHelloMessage("ziara"));

		assertEquals("Invalid Input", ex.getMessage());
	}

	@Test
	void throwErrorForEmptyName() {
		InvalidInputExeption ex = assertThrows(InvalidInputExeption.class, () -> helloWorldService.getHelloMessage(""));

		assertEquals("Invalid Input", ex.getMessage());
	}

	@Test
	void throwErrorForBlankName() {
		InvalidInputExeption ex = assertThrows(InvalidInputExeption.class,
				() -> helloWorldService.getHelloMessage("      "));

		assertEquals("Invalid Input", ex.getMessage());
	}

	@Test
	void throwErrorForNullName() {
		InvalidInputExeption ex = assertThrows(InvalidInputExeption.class,
				() -> helloWorldService.getHelloMessage(null));

		assertEquals("Invalid Input", ex.getMessage());
	}

}
