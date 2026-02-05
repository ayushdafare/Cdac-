package com.sunbeam.dto;

import java.time.LocalDate;

import com.sunbeam.entities.CompanyEnum;
import com.sunbeam.entities.User;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VehicleRequestDTO 
{
	private String vName;
	private CompanyEnum company;
	private String vNumber;
	private String vType;
	private Long userId;
	private LocalDate purchaseDate;
}
