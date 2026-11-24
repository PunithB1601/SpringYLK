package com.ecomm.app.runner;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.ecomm.app.entity.Category;
import com.ecomm.app.entity.Product;
import com.ecomm.app.entity.Profile;
import com.ecomm.app.entity.User;
import com.ecomm.app.repository.CategoryRepository;
import com.ecomm.app.repository.ProductRepository;
import com.ecomm.app.repository.ProfileRepository;
import com.ecomm.app.repository.UserRepository;

import jakarta.transaction.Transactional;

@Component
public class TestRuner implements CommandLineRunner {

	@Autowired
	private UserRepository urepo;
	
	@Autowired
	private ProfileRepository prepo;
	
	@Autowired
	private ProductRepository prorepo;
	
	@Autowired
	private CategoryRepository crepo;
	
	@Transactional
	@Override
	public void run(String... args) throws Exception {
	
		User u=new User();
		u.setEmail("varun@gmail.com");
		u.setPassword("1234");
		
		Profile p=new Profile();
		p.setName("Varun");
		p.setPhone("1234651234");
		p.setUser(u);
		
		createUser(u,p);
		
		
	}
	
	@Transactional(rollbackOn = ArithmeticException.class)
	public void createUser(User u, Profile p) {
		
		urepo.save(u);
		
		System.out.println("User saved");
		
		int a=10/0;
		
		prepo.save(p);
		
		System.out.println("Profile Saved");
	}
		
}
