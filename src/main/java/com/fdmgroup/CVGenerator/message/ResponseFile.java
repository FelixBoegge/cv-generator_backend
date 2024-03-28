package com.fdmgroup.CVGenerator.message;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
public class ResponseFile {
	
	private String name;
	private String url;
	private String type;
	private long size;

}
