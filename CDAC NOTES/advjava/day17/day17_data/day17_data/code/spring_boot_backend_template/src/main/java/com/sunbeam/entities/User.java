package com.sunbeam.entities;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "user")
public class User 
{
	
	@Id
	@Column(name = "U_ID", unique = true)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long uid;
	
	@NotBlank(message = "Name can't be blank")
	@Column(name = "U_Name")
	private String name;
	
	@NotBlank(message = "Email can't be blank")
	@Column(name = "U_Email")
	private String email;
	
	@NotBlank(message = "Password can't be blank")
	@Column(name = "U_Pass", nullable = false)
	@Size(min = 6, message = "Password must contains min 6 characters")
	private String password;
	
	@NotBlank(message = "City can't be blank")
	@Column(name = "U_City")
	private String city;
	
	@NotBlank(message = "Contact_No can't be blank")
	@Column(name = "U_ContactNo")
	@Pattern(regexp = "^[0-9]{10}$",  message = "Contact_No must be 10n digits")
	private String contact_No;
	
	@NotNull(message = "Birthdate can't be blank")
	@Column(name = "U_BirthDate")
	private LocalDate birth_Date;
	

	@OneToMany(mappedBy = "userId", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<Vehicle> vehicles = new ArrayList<>();

	
	public void addVehicle(Vehicle newVehicle)
	{
		this.vehicles.add(newVehicle);
		newVehicle.setUserId(this);
	}

	public User(@NotBlank(message = "Name can't be blank") String name,
			@NotBlank(message = "Email can't be blank") String email,
			@NotBlank(message = "Password can't be blank") @Size(min = 6, message = "Password must contains min 6 characters") String password,
			@NotBlank(message = "City can't be blank") String city,
			@NotBlank(message = "Contact_No can't be blank") @Pattern(regexp = "^[0-9]{10}$", message = "Contact_No must be 10n digits") String contact_No,
			@NotNull(message = "Birthdate can't be blank") LocalDate birth_Date) {
		super();
		this.name = name;
		this.email = email;
		this.password = password;
		this.city = city;
		this.contact_No = contact_No;
		this.birth_Date = birth_Date;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
