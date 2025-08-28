package com.eschool.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.eschool.model.JwtUtil;
import com.eschool.model.Users;
import com.eschool.repo.UserRepositry;


@CrossOrigin(origins = "http://localhost:5173")
@RestController
public class UserController {
	
	@Autowired
	UserRepositry urepo;
	@Autowired
	JwtUtil jwt;
	
	@PostMapping(value="/signup")
	public HashMap<String,String> signup(@RequestBody Users user) {
		HashMap<String,String> response=new HashMap<>();
		urepo.save(user);
		String token = jwt.generateToken(user.getEmail());
		response.put("token", token);
		System.out.println("signout");
		
		
		return response;
		
	}
	@PostMapping("/login")
	public HashMap<String,String> login(@RequestBody Map<String, String> body) {
		HashMap<String,String> response=new HashMap<>();
		String email = body.get("email");
        String password = body.get("password");

        Users user = urepo.findById(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!user.getPassword().equals(password)) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwt.generateToken(user.getEmail());
        response.put("token", token);
        System.out.println("login");
        return response;
		
	}
	@PostMapping("/info")
	public HashMap<String,String> info(@RequestBody Map<String, String> request) {
		HashMap<String,String> response=new HashMap<>();
		String token = request.get("token");

        String email = jwt.extractEmail(token);
		response.put("email", email);
		System.out.println("info");
		
		
		return response;
		
	}
    

}
