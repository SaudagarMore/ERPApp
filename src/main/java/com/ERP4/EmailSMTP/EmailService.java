package com.ERP4.EmailSMTP;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

	@Autowired
	private JavaMailSender mailSender;
	
	public String sendWelcomeEmail(String mail, String clientname) {
		SimpleMailMessage sm = new SimpleMailMessage();
		
		sm.setFrom("padma92shelke@gmail.com");
		sm.setTo(mail);
		sm.setSubject("Welcome our ERP System");
		
		sm.setText("Welcome "+ clientname+" , "
				+ "We noticed a new sign-in to your Google Account on a Windows device. "
				+ "If this was you, you don’t need to do anything. "
				+ "If not, we’ll help you secure your account.\r\n"
				+ "Check activity");
	
		mailSender.send(sm);
		return "mail sent successfull!!";
	}
}
