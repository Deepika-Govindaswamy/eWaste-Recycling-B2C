package com.sheffield.ewaste.payment;

import com.sheffield.ewaste.dataretrieval.DataRetrivalService;
import com.sheffield.ewaste.dataretrieval.EmailContent;
import com.sheffield.ewaste.dataretrieval.EmailService;
import com.stripe.exception.StripeException;
import com.stripe.model.Charge;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.mail.MessagingException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.MailException;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.CompletableFuture;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/payment")
public class ChargeController {

    private final ChargeService chargeService;
    private final EmailService emailService;
    private final DataRetrivalService dataRetrivalService;

    /**
     * Handles the payment process for data retrieval and sends a confirmation email.
     */
    @PostMapping("/charge")
    @Tag(name = "eWaste API", description = "charge function")
    public ResponseEntity<ChargeDTO> createCharge(@RequestBody ChargeRequest request) {
        try {
            // Server-side revalidation of price
            float calculatedPrice = dataRetrivalService.calculatePrice(
                    request.getDataType(),
                    request.getDataSize(),
                    request.getDataDuration()
            );

            long amountInCents = Math.round(calculatedPrice * 100);

            // Perform Stripe charge
            Charge charge = chargeService.chargeCreditCard(request.getToken(), amountInCents);

            // Send confirmation email asynchronously
            CompletableFuture.runAsync(() -> {
                try {
                    EmailContent emailContent = new EmailContent(
                            request.getCustomerEmail(),
                            String.valueOf(calculatedPrice),
                            request.getDataType(),
                            request.getDataSize(),
                            request.getDataDuration(),
                            request.getSecureLink()
                    );
                    emailService.sendDataRetrievalConfirmation(emailContent);
                } catch (MailException e) {
                    log.error("Failed to send confirmation email", e);
                }
            });

            return ResponseEntity.ok(new ChargeDTO(charge));

        } catch (StripeException e) {
            log.error("Stripe payment failed", e);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
}