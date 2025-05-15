package com.sheffield.ewaste.sendemail;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/subscription")
@RequiredArgsConstructor
public class EmailController {

    private final EmailService emailService;

    @PostMapping("/subscribe")
    public ResponseEntity<?> subscribe(@RequestParam String email,
                                       @RequestParam String firstName,
                                       @RequestParam String lastName) {
        EmailContent subscriptionEmail = EmailContent.subscription(email, firstName, lastName);
        emailService.sendEmail(subscriptionEmail);
        return ResponseEntity.ok(Map.of("message", "Subscription successful, confirmation email sent."));
    }

    @PostMapping("/send-secure-link")
    public ResponseEntity<?> sendSecureLink(@RequestParam String email,
                                            @RequestParam String orderNumber) {

        String link = "https://ewaste.cc/mobile-order-detail?orderId=" + orderNumber;

        EmailContent secureEmail = EmailContent.secureLink(email, link);
        emailService.sendEmail(secureEmail);
        return ResponseEntity.ok(Map.of("message", "Secure link email sent."));
    }
}