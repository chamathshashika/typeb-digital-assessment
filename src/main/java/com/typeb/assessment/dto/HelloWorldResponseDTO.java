package com.typeb.assessment.dto;

public class HelloWorldResponseDTO {

	private String message;

	public HelloWorldResponseDTO(String message) {

		this.message = message;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

}
