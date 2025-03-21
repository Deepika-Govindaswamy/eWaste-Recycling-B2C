package com.sheffield.ewaste.payment;

import com.stripe.exception.StripeException;
import com.stripe.model.Charge;
import io.swagger.v3.oas.annotations.Operation;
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

//    @PostMapping("/charge")
//    public ResponseEntity<Charge> chargeCard(@RequestParam String token, @RequestParam double amount) throws Exception {
//        Charge charge = chargeService.chargeCreditCard(token, amount);
//        return ResponseEntity.ok(charge);
//    }

    @PostMapping("/charge")
    @Operation(summary = "charge method", description = "The charge method is not complete")
    public Charge createCharge(@RequestParam String token, @RequestParam int amount) throws StripeException {
        Charge charge = chargeService.chargeCreditCard(token, amount);
        return charge;
    }
}
