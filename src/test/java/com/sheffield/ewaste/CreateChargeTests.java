package com.sheffield.ewaste;

import com.sheffield.ewaste.DeviceOwner.PaymentIntegrataion.CreateCharge;
import com.stripe.model.Charge;
import com.stripe.param.ChargeCreateParams;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class CreateChargeTests {
    private CreateCharge createCharge;

    @Test
    void testAPI() throws Exception {
        createCharge = new CreateCharge();
        Charge charge = createCharge.chargeCreditCard("tok_visa",10);

        assertThat(charge.getPaid()).isTrue(); // payment status
        assertThat(charge.getStatus()).isEqualTo("succeeded"); // charge status
        assertThat(charge.getAmount()).isEqualTo(1000L); // charge amount
        assertThat(charge.getCurrency()).isEqualTo("gbp"); // charge currency
    }
}
