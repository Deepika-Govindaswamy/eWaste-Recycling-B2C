package com.sheffield.ewaste.payment;

import com.stripe.model.Charge;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payment")
public class ChargeController {
    @Autowired
    private ChargeService chargeService;

    @PostMapping("/charge")
    public ResponseEntity<Charge> chargeCard(@RequestParam String token, @RequestParam double amount) throws Exception {
        Charge charge = chargeService.chargeCreditCard(token, amount);
        return ResponseEntity.ok(charge);
    }
}
