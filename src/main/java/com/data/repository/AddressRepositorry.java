package com.data.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.data.model.Address;
import com.data.model.User;

public interface AddressRepositorry extends JpaRepository<Address, Integer>{
	List<Address> findByUser(User user);
	
	

}
