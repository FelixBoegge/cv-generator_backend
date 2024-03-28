package com.fdmgroup.CVGenerator.message;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
public class ResponseMessage {
	
	private String message;
	
	public ResponseMessage(String message) {
		this.message = message;
	}

}
