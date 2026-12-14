package com.airline.airline_management_system.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.airline.airline_management_system.dto.LoginDTO;
import com.airline.airline_management_system.dto.UserDTO;
import com.airline.airline_management_system.entity.User;
import com.airline.airline_management_system.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    public User register(UserDTO dto) {
    	
    	if(repo.existsByEmail(dto.getEmail())){
    	    throw new RuntimeException("Email already exists");
    	}
    	
        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        return repo.save(user);
    }

    public List<User> getAllUsers() {
        return repo.findAll();
    }
    
//    public User login(UserDTO dto){
//        return repo.findByEmailAndPassword(dto.getEmail(), dto.getPassword());
//    }
//    public User login(UserDTO dto) {
//		User user = repo.findByEmail(dto.getEmail()).orElseThrow(() -> new RuntimeException("User Not Found"));
//		if(!user.getPassword().equals(dto.getPassword())) {
//			throw new RuntimeException("Invalid Password");
//		}
//		return user;
//	}
    public User login(LoginDTO dto) {

        User user = repo.findByEmail(dto.getEmail())
                .orElseThrow(() ->
                        new RuntimeException("User Not Found"));

        if (!user.getPassword().equals(dto.getPassword())) {
            throw new RuntimeException("Invalid Password");
        }

        return user;
    }

}



