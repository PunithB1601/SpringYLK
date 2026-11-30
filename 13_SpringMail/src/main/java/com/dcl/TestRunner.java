package com.dcl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.dcl.service.EmailService;

@Component
public class TestRunner implements CommandLineRunner {

	@Autowired
	private EmailService eservice;
	
	@Override
	public void run(String... args) throws Exception {
		
		String to="chandupcreddy475@gmail.com";
		String message= "This is a test mail from Spring Project";
		eservice.sendMail(to, message);
		
		System.out.println("Mail Sent!");

	}

}
