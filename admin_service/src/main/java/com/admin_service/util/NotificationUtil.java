package com.admin_service.util;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;

import com.admin_service.entity.AdminLogin;

import jakarta.mail.internet.MimeMessage;

public class NotificationUtil {

	
	private JavaMailSender javaMailSender;
	
	/**
	 * @param javaMailSender
	 */
	@Autowired
	public NotificationUtil(JavaMailSender javaMailSender) {
		super();
		this.javaMailSender = javaMailSender;
	}
//---------------------------Email notification unit----------------------------------
	public void sendEmail(AdminLogin user, String url) {
		// TODO Auto-generated method stub
		String from = "###user_email###";
		String to = user.getEmail();
		String subject = "Account Verfication";
		String content = "Dear [[name]],<br>" + "Please click the link below to verify your registration:<br>"
				+ "<h3><a href=\"[[URL]]\" target=\"_self\">VERIFY</a></h3>" + "Thank you,<br>" + "Team";

		try {

			MimeMessage message = javaMailSender.createMimeMessage();
			MimeMessageHelper helper = new MimeMessageHelper(message);

			helper.setFrom(from, "###USER###");
			helper.setTo(to);
			helper.setSubject(subject);

			content = content.replace("[[name]]", user.getName());
			String siteUrl = url + "/verify?code=" + user.getVerificationCode();

			System.out.println(siteUrl);

			content = content.replace("[[URL]]", siteUrl);

			helper.setText(content, true);

			javaMailSender.send(message);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
