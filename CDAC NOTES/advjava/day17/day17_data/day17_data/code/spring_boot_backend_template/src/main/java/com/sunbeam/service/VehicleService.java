package com.sunbeam.service;

import java.util.List;

import com.sunbeam.dto.ApiResponse;
import com.sunbeam.dto.VehicleRequestDTO;
import com.sunbeam.dto.VehicleResponseDTO;

public interface VehicleService 
{
	 	ApiResponse addNewVehicle(VehicleRequestDTO newVehicle); 
	 	
	 	List<VehicleResponseDTO> getVehiclesByUserName(String userName) throws Exception;
}
