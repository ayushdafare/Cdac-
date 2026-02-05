package com.sunbeam.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sunbeam.entities.Vehicle;

public interface VehicleDao extends JpaRepository<Vehicle, Long>
{
	List<Vehicle> findByUserId_name(String uName);
}
