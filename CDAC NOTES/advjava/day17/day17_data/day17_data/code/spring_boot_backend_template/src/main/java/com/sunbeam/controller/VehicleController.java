package com.sunbeam.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sunbeam.dto.ApiResponse;
import com.sunbeam.dto.VehicleRequestDTO;
import com.sunbeam.dto.VehicleResponseDTO;
import com.sunbeam.service.VehicleService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/vehicle")
@AllArgsConstructor
@CrossOrigin(origins = "http://localhost:9090/")
public class VehicleController 
{
	public final VehicleService vehicleService;
	@PostMapping("/add")
	public ResponseEntity<?> addVehicle(@RequestBody @Valid VehicleRequestDTO vehicle)
	{
		System.out.println("Add Vehicle");
		return ResponseEntity.status(HttpStatus.CREATED).body(vehicleService.addNewVehicle(vehicle));
	}
	
	@GetMapping("/user/{name}")
	ResponseEntity<?> getVehicleByUserName(String name) throws Exception
	{
		List<VehicleResponseDTO> list = vehicleService.getVehiclesByUserName(name);
		if (list.isEmpty()) {
	        ApiResponse response = new ApiResponse(LocalDateTime.now(), "No vehicles found for user: " + name);
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	    }

		return ResponseEntity.ok(list);	
	}
}
