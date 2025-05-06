package com.sheffield.ewaste.payment;

import com.sheffield.ewaste.dataretrieval.EmailContent;
import com.sheffield.ewaste.dataretrieval.EmailService;
import com.stripe.exception.StripeException;
import com.stripe.model.Charge;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.MailException;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/payment")
public class ChargeController {

    @Autowired
    private ChargeService chargeService;

    @Autowired
    private EmailService emailService;

    /**
     * Handles the payment process for data retrieval and sends a confirmation email.
     */
    @PostMapping("/charge")
    @Tag(name = "eWaste API", description = "charge function")
    public ResponseEntity<ChargeDTO> createCharge(@RequestBody ChargeRequest request) {
        try {
            // Convert price in dollars to Stripe amount in cents (integer)
            int amountInCents = (int) Math.round(request.getAmount() * 100);

            // Process payment with Stripe
            Charge charge = chargeService.chargeCreditCard(request.getToken(), amountInCents);

            // Send confirmation email asynchronously
            CompletableFuture.runAsync(() -> {
                try {
                    EmailContent emailContent = new EmailContent(
                            request.getCustomerEmail(),
                            Double.toString(request.getAmount()), // still send price in dollars
                            request.getDataType(),
                            request.getDataSize(),
                            request.getDataDuration(),
                            request.getSecureLink()
                    );
                    emailService.sendDataRetrievalConfirmation(emailContent);
                } catch (MailException e) {
                    e.printStackTrace();
                }
            });

            // Return charge details
            return ResponseEntity.ok(new ChargeDTO(charge));

        } catch (StripeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
}
