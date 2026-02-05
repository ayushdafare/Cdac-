package com.sunbeam.dto;

import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class ApiResponse 
{
	private LocalDateTime time;
	private String message;
	public ApiResponse(LocalDateTime time, String message) 
	{
		super();
		this.time = time;
		this.message = message;
	}
	
}
