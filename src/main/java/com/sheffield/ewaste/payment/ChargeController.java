package com.sheffield.ewaste.payment;

import com.sheffield.ewaste.dataretrieval.EmailContent;
import com.sheffield.ewaste.dataretrieval.EmailService;
import com.stripe.exception.StripeException;
import com.stripe.model.Charge;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.MailException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CompletableFuture;


@RestController
@RequestMapping("/payment")
public class ChargeController {

    @Autowired
    private ChargeService chargeService;

    @Autowired
    private EmailService emailService;

    /**
     * Handles the payment process for data retrieval and sends a confirmation email.
     */
    @PostMapping("/charge")
    @Tag(name = "eWaste API", description = "charge function")
    public ResponseEntity<ChargeDTO> createCharge(@RequestBody ChargeRequest request) {
        try {
            // First: process payment
            Charge charge = chargeService.chargeCreditCard(request.getToken(), request.getAmount());

            // Second: send confirmation email asynchronously
            CompletableFuture.runAsync(() -> {
                try {
                    EmailContent emailContent = new EmailContent(
                            request.getCustomerEmail(),
                            Double.toString(request.getAmount()),
                            request.getDataType(),
                            request.getDataSize(),
                            request.getDataDuration(),
                            request.getSecureLink()
                    );
                    emailService.DataRetrievalConfirm(emailContent);
                } catch (MailException e) {
                    e.printStackTrace();
                }
            });

            return ResponseEntity.ok(new ChargeDTO(charge));

        } catch (StripeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
}

//@RestController
//@RequestMapping("/payment")
//public class ChargeController {
//    @Autowired
//    private ChargeService chargeService;
//    @Autowired
//    private EmailService emailService;
//
//    /**
//     * handle payment, it actually should move to data retrieval folder. However, there is only payment scene,
//     * I will just put it here.
//     *
//     * @param token received the frontend token
//     * @param amount send amount
//     * @return charge data transfer object
//     * @throws StripeException exception when payment
//     */
//    @PostMapping("/charge")
//    @Tag(name = "eWaste API", description = "charge function")
//    public ResponseEntity<ChargeDTO> createCharge(
//            @RequestParam String token,
//            @RequestParam double amount,
//            @RequestParam String dataType,
//            @RequestParam String dataSize,
//            @RequestParam String dataDuration,
//            @RequestParam String customerEmail,
//            @RequestParam String secureLink)
//    {
//        try{
//            //first charge
//            Charge charge = chargeService.chargeCreditCard(token, amount);
//
//            //second try charge then send email
//            CompletableFuture.runAsync(() -> {
//                try {
//                    EmailContent emailContent = new EmailContent(
//                            customerEmail,
//                            Double.toString(amount),
//                            dataType,
//                            dataSize,
//                            dataDuration,
//                            secureLink);
//                    emailService.DataRetrievalConfirm(emailContent);
//                } catch (MailException e) {
//                    e.printStackTrace();
//                }
//            });
//
//            //return result
//            return ResponseEntity.ok(new ChargeDTO(charge));
//        } catch (StripeException e) {
//            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
//        }
//    }
//}

