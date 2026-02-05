package com.sunbeam.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sunbeam.dao.UserDao;
import com.sunbeam.dao.VehicleDao;
import com.sunbeam.dto.ApiResponse;
import com.sunbeam.dto.VehicleRequestDTO;
import com.sunbeam.dto.VehicleResponseDTO;
import com.sunbeam.entities.User;
import com.sunbeam.entities.Vehicle;

import lombok.AllArgsConstructor;

@Service
@Transactional
@AllArgsConstructor
public class VehicleServiceImpl implements VehicleService{

	private final UserDao userdao;
	private final VehicleDao vehicledao;
	private final ModelMapper modelmapper;
	
	@Override
	public ApiResponse addNewVehicle(VehicleRequestDTO newVehicle) {
			
		Optional<User> optionaluser = userdao.findById(newVehicle.getUserId());
		User user = optionaluser.orElseThrow(()->
		new RuntimeException("User not found with id"+newVehicle.getUserId()));
		
		Vehicle vehicle = modelmapper.map(newVehicle, Vehicle.class);
		vehicle.setUserId(user);
		
		
		Vehicle savedvehicle = vehicledao.save(vehicle);
		return new ApiResponse(LocalDateTime.now(), "Vehicle added successfully with ID " +savedvehicle.getUserId().getUid());
	}

	@Override
	public List<VehicleResponseDTO> getVehiclesByUserName(String userName) throws Exception {
		
		List<Vehicle> vehicle = vehicledao.findByUserId_name(userName);	
		
		if(vehicle.isEmpty())
		{
			throw new Exception("No vehicles found for user: " + userName);
		}
		
		
		return vehicle.stream()
	            .map(v -> modelmapper.map(vehicle, VehicleResponseDTO.class))
	            .toList();
		}

}
