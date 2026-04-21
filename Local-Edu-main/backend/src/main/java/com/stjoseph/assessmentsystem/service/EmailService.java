package com.stjoseph.assessmentsystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmail;

    // 🔹 Reusable method to create email
    private SimpleMailMessage createMessage(String to, String subject, String text) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmail);   // ✅ IMPORTANT FIX
        message.setTo(to);
        message.setSubject(subject);
        message.setText(text);
        return message;
    }

    // 🔹 OTP Email
    @Async
    public void sendOTP(String email, String otp) {
        String text = "Your verification OTP is: " + otp +
                "\n\nThis OTP will expire in 5 minutes." +
                "\n\nRegards,\nSt. Joseph's Assessment System";

        mailSender.send(createMessage(
                email,
                "Email Verification - St. Joseph's Assessment System",
                text
        ));
    }

    // 🔹 Assessment Notification
    @Async
    public void sendAssessmentNotification(String email, String assessmentTitle, String startTime) {
        String text = "A new assessment '" + assessmentTitle + "' has been assigned to you.\n\n" +
                "Start Time: " + startTime + "\n\n" +
                "Please log in to your portal to take the assessment.\n\n" +
                "Regards,\nSt. Joseph's Assessment System";

        mailSender.send(createMessage(
                email,
                "New Assessment Assigned - " + assessmentTitle,
                text
        ));
    }

    // 🔹 Chat Notification
    @Async
    public void sendChatNotification(String email, String senderName, String messageText) {
        String text = senderName + " has sent you a message:\n\n" +
                messageText + "\n\n" +
                "Please log in to your portal to reply.\n\n" +
                "Regards,\nSt. Joseph's Assessment System";

        mailSender.send(createMessage(
                email,
                "New Message from " + senderName,
                text
        ));
    }

    // 🔹 Alumni Approval
    @Async
    public void sendAlumniApprovalNotification(String email, boolean approved) {
        String subject;
        String text;

        if (approved) {
            subject = "Alumni Verification Approved - Login Credentials";
            text = "Congratulations! Your verification as an alumnus has been approved.\n\n" +
                    "Login Details:\n" +
                    "Email: " + email + "\n" +
                    "Password: alumni123\n\n" +
                    "Please login and change your password immediately.\n\n" +
                    "Regards,\nSt. Joseph's Assessment System";
        } else {
            subject = "Alumni Verification Status Update";
            text = "We regret to inform you that your alumni verification was not approved.\n\n" +
                    "Please contact management for more details.\n\n" +
                    "Regards,\nSt. Joseph's Assessment System";
        }

        mailSender.send(createMessage(email, subject, text));
    }

    // 🔹 Generic Mail
    @Async
    public void sendSimpleMessage(String email, String subject, String text) {
        mailSender.send(createMessage(
                email,
                subject,
                text + "\n\nRegards,\nSt. Joseph's Assessment System"
        ));
    }
}