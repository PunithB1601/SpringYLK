package com.dcl.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

	@Autowired
	private JavaMailSender sender;
	
	public void registerEmail(String name, String email) {
		
		SimpleMailMessage message=new SimpleMailMessage();
		message.setTo(email);
		message.setSubject("Employee Account Created");
		message.setText("Hello "+name+", Your account has been created successfully!");
		sender.send(message);
	}
	
}
