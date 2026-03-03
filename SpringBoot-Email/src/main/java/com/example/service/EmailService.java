package com.example.service;

import java.time.LocalDateTime;

import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;

import com.example.entity.EmailLog;
import com.example.entity.Employee;
import com.example.repository.EmailLogRepository;

import jakarta.mail.internet.MimeMessage;

@Service
public class EmailService {

	private final JavaMailSender mailSender;
	private final SpringTemplateEngine templateEngine;
	private final EmailLogRepository logRepository;

	public EmailService(JavaMailSender mailSender, SpringTemplateEngine templateEngine,
			EmailLogRepository logRepository) {
		this.mailSender = mailSender;
		this.templateEngine = templateEngine;
		this.logRepository = logRepository;
	}

	@Async
	public void sendWelcomeEmail(Employee employee) {

		EmailLog log = new EmailLog();
		log.setRecipient(employee.getEmail());
		log.setSubject("Welcome to Company");
		log.setSentAt(LocalDateTime.now());

		try {
			MimeMessage message = mailSender.createMimeMessage();
			MimeMessageHelper helper = new MimeMessageHelper(message, true);

			Context context = new Context();
			context.setVariable("name", employee.getName());
			context.setVariable("department", employee.getDepartment());

			String htmlContent = templateEngine.process("welcome-template", context);

			helper.setTo(employee.getEmail());
			helper.setSubject("Welcome to Company");
			helper.setText(htmlContent, true);

			mailSender.send(message);

			log.setStatus("SUCCESS");
		} catch (Exception e) {
			log.setStatus("FAILED");
		}

		logRepository.save(log);

	}

}
