package com.sheffield.ewaste.homepage;

import com.sheffield.ewaste.dataretrieval.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/homepage")
@RequiredArgsConstructor
public class HomepageController {

    private final EmailService emailService;

    @PostMapping("/subscribe")
    public ResponseEntity<?> subscribe(@RequestParam String email,
                                       @RequestParam String firstName,
                                       @RequestParam String lastName) {
        SubscriptionEmailContent content = new SubscriptionEmailContent(email, firstName, lastName);
        emailService.sendSubscriptionConfirmation(content);
        return ResponseEntity.ok(Map.of("message", "Subscription successful, confirmation email sent."));
    }
}