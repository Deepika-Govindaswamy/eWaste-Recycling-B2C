package com.sheffield.ewaste.payment;

import com.sheffield.ewaste.payment.ChargeService;
import com.stripe.exception.StripeException;
import com.stripe.model.Charge;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class ChargeTests {
    @Autowired
    private ChargeService chargeService;

    /**
     * test Stripe api
     * @throws StripeException throws StripeException
     */
    @Test
    void testAPI() throws StripeException {
        Charge charge = chargeService.chargeCreditCard("tok_visa",10);

        assertThat(charge.getPaid()).isTrue(); // payment status
        assertThat(charge.getStatus()).isEqualTo("succeeded"); // charge status
        assertThat(charge.getAmount()).isEqualTo(1000L); // charge amount
        assertThat(charge.getCurrency()).isEqualTo("gbp"); // charge currency
    }
}
