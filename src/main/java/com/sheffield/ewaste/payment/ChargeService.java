package com.sheffield.ewaste.payment;

import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.Charge;
import com.stripe.param.ChargeCreateParams;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class ChargeService {

    @Value("${stripe.api.test-private-key}")
    private String stripeTestPrivateKey;

    private static final String DEFAULT_CURRENCY_CODE = "GBP";

    @PostConstruct
    public void init() {
        Stripe.apiKey = stripeTestPrivateKey;
    }

    /**
     * Charge credit card with a pre-calculated amount in cents.
     * Stripe requires the smallest currency unit (e.g., cents).
     *
     * @param token Stripe token from frontend
     * @param amountInCents amount to charge in cents (e.g., £29.99 → 2999)
     * @return Stripe Charge object
     * @throws StripeException if payment fails
     */
    public Charge chargeCreditCard(String token, int amountInCents) throws StripeException {
        System.out.println("Charging card with key: " + stripeTestPrivateKey);

        ChargeCreateParams chargeCreateParams = ChargeCreateParams.builder()
                .setAmount((long) amountInCents)
                .setCurrency(DEFAULT_CURRENCY_CODE)
                .setSource(token)
                .build();

        return Charge.create(chargeCreateParams);
    }
}
