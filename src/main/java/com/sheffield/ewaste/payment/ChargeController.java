package com.sheffield.ewaste.payment;

import com.stripe.exception.StripeException;
import com.stripe.model.Charge;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payment")
public class ChargeController {
    @Autowired
    private ChargeService chargeService;

    /**
     * handle payment
     *
     * @param token received the frontend token
     * @param amount send amount
     * @return charge data transfer object
     * @throws StripeException exception  of payment
     */
    @PostMapping("/charge")
    @Tag(name = "eWaste API", description = "charge function")
    public ChargeDTO createCharge(@RequestParam String token, @RequestParam int amount) throws StripeException {
        Charge charge = chargeService.chargeCreditCard(token, amount);
        return new ChargeDTO(charge);
    }
}

