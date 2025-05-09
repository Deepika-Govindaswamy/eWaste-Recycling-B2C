package com.sheffield.ewaste.payment;

import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.Charge;
import com.stripe.param.ChargeCreateParams;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class ChargeService {

    @Value("${stripe.api.test-private-key}")
    private String stripeTestPrivateKey;

    private static final String DEFAULT_CURRENCY_CODE = "GBP";

    @PostConstruct
    public void init() {
        Stripe.apiKey = stripeTestPrivateKey;
        log.info("Stripe API key initialized.");
    }

    /**
     * Charge a credit card using Stripe.
     *
     * @param token           Stripe token received from frontend
     * @param amountInCents   Amount to charge in the smallest currency unit (e.g., pence)
     * @return Charge object returned by Stripe
     * @throws StripeException If Stripe fails to process the payment
     */
    public Charge chargeCreditCard(String token, long amountInCents) throws StripeException {
        log.info("Charging card with amount: {} {}", amountInCents, DEFAULT_CURRENCY_CODE);

        ChargeCreateParams params = ChargeCreateParams.builder()
                .setAmount(amountInCents)
                .setCurrency(DEFAULT_CURRENCY_CODE)
                .setSource(token)
                .build();

        return Charge.create(params);
    }
}