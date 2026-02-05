package com.sunbeam.dto;

import java.time.LocalDate;

import com.sunbeam.entities.CompanyEnum;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VehicleResponseDTO 
{
	private String vName;
	private CompanyEnum company;
	private String vNumber;
	private String vType;
	private LocalDate purchaseDate;
	private String userName;
}
