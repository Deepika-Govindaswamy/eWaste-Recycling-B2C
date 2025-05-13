package com.sheffield.ewaste.payment;

import com.sheffield.ewaste.dataretrieval.DataRetrivalService;
import com.stripe.exception.StripeException;
import com.stripe.model.Charge;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/payment")
public class ChargeController {

    private final ChargeService chargeService;
    private final DataRetrivalService dataRetrivalService;

    /**
     * Handles the payment process for data retrieval.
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

            return ResponseEntity.ok(new ChargeDTO(charge));

        } catch (StripeException e) {
            log.error("Stripe payment failed", e);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
}