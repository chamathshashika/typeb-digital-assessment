package com.typeb.assessment.controller;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import com.typeb.assessment.exception.GlobalExceptionHandler;
import com.typeb.assessment.service.HelloWorldService;

import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

@WebMvcTest(HelloWorldController.class)
@Import({ HelloWorldService.class, GlobalExceptionHandler.class })
public class HelloWorldControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@Test
	void shouldReturn200ForValidUpperCaseName() throws Exception {
		mockMvc.perform(get("/hello-world").param("name", "Alice")).andExpect(status().isOk())
				.andExpect(content().contentType("application/json"))
				.andExpect(jsonPath("$.message").value("Hello Alice"));
	}

	@Test
	void shouldReturn200ForValidLowerCaseName() throws Exception {
		mockMvc.perform(get("/hello-world").param("name", "henry")).andExpect(status().isOk())
				.andExpect(content().contentType("application/json"))
				.andExpect(jsonPath("$.message").value("Hello henry"));
	}

	@Test
	void shouldReturn400ForInvalidUpperCaseNameNtoZ() throws Exception {
		mockMvc.perform(get("/hello-world").param("name", "Poul")).andExpect(status().isBadRequest())
				.andExpect(content().contentType("application/json"))
				.andExpect(jsonPath("$.error").value("Invalid Input"));
	}

	@Test
	void shouldReturn400ForInvalidLowercaseNameNtoZ() throws Exception {
		mockMvc.perform(get("/hello-world").param("name", "ziara")).andExpect(status().isBadRequest())
				.andExpect(content().contentType("application/json"))
				.andExpect(jsonPath("$.error").value("Invalid Input"));
	}

	@Test
	void shouldThrowExceptionForEmptyName() throws Exception {
		mockMvc.perform(get("/hello-world").param("name", "")).andExpect(status().isBadRequest())
				.andExpect(content().contentType("application/json"))
				.andExpect(jsonPath("$.error").value("Invalid Input"));
	}

	@Test
	void shouldThrowExceptionForBlankName() throws Exception {
		mockMvc.perform(get("/hello-world").param("name", "      ")).andExpect(status().isBadRequest())
				.andExpect(content().contentType("application/json"))
				.andExpect(jsonPath("$.error").value("Invalid Input"));
	}

}
