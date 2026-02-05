package com.sunbeam.entities;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "vehicle")
public class Vehicle 
{
	@Id
	@Column(name = "V_Id", unique = true)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	
	@NotBlank(message = "Vehicle name can't be null")
	@Column(name = "V_Name")
	private String vName;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "V_Company")
	private CompanyEnum company;
	
	@NotBlank(message = "Vehicle number can't be null")
	@Column(name = "V_Number")
	private String vNumber;
	
	@NotBlank(message = "Vehicle type can't be null")
	@Column(name = "V_Type")
	private String vType;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="user_id", nullable = false)
	private User userId;
	
	@NotNull(message = "Purchase Date can't be blank")
	@Column(name="P_Date")
	private LocalDate purchaseDate;

	public Vehicle(@NotBlank(message = "Vehicle name can't be null") String vName, CompanyEnum company,
			@NotBlank(message = "Vehicle number can't be null") String vNumber,
			@NotBlank(message = "Vehicle type can't be null") String vType,
			@NotNull(message = "Purchase Date can't be blank") LocalDate purchaseDate) {
		super();
		this.vName = vName;
		this.company = company;
		this.vNumber = vNumber;
		this.vType = vType;
		this.purchaseDate = purchaseDate;
	}
	
	
	
	
}
