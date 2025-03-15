package com.sheffield.ewaste.DeviceOwner.PaymentIntegrataion;

import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.Charge;
import com.stripe.param.ChargeCreateParams;

public class CreateCharge {
    final String PRIVATE_KEY_TEST=
            "sk_test_51R1Srt01KLYJsxPt2PBW1eFJtHXJSw1xg6pxUQaSr6ArlXDtZakErBYir36A8m9mtkaatHU4paxECo58vwgeGXwU00gwK4HIAH";
    final String DEFAULT_CURRENCY_CODE = "GBP";
    final int CONVERT_CONSTANT = 100;
    /**
     * Assigned apiKey to Stripe.
     * Using Secret key here instead of Publishable key.
     */
    public CreateCharge() {
        Stripe.apiKey = PRIVATE_KEY_TEST;
    }

    /**
     * Build charge object
     * Stripe use the smallest coin units, so need multiple a constant to convert
     * https://docs.stripe.com/connect/testing
     * @param token Stripe return token
     * @param amount money
     * @return charge object to allow backend handle charge
     * @throws StripeException error on payment
     */
    public Charge chargeCreditCard(String token, double amount) throws StripeException {
        ChargeCreateParams chargeCreateParams = ChargeCreateParams.builder()
                .setAmount((long)amount * CONVERT_CONSTANT)
                .setCurrency(DEFAULT_CURRENCY_CODE)
                .setSource(token)
                .build();
        Charge charge = Charge.create(chargeCreateParams);
        return charge;
    }
}
