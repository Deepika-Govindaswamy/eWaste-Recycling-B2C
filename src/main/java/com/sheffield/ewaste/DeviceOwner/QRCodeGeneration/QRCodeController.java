package com.sheffield.ewaste.DeviceOwner.QRCodeGeneration;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.zxing.WriterException;
import com.sheffield.ewaste.ElectronicDevice.DeviceEntity;
import com.sheffield.ewaste.ElectronicDevice.DeviceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.fasterxml.jackson.databind.SerializationFeature;
import java.io.IOException;
import java.util.HashMap;
import java.util.*;

@RestController
@RequiredArgsConstructor
public class QRCodeController {

    private final QRCodeGenerator qrCodeGenerator;
    private final DeviceRepository deviceRepository;

    @GetMapping("/generate-qr")
    public ResponseEntity<byte[]> generateQRCode(@RequestParam Integer deviceOwnerId, @RequestParam Boolean recycle) throws WriterException, IOException {

        Optional<DeviceEntity> deviceOwnerDetails = deviceRepository.findById(deviceOwnerId);

        if (deviceOwnerDetails.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Map<String, String> qrcodeDataMap = new HashMap<>();

        // This data should be fetched from order table once it has been implemented.
        String refferalCharges = "10";

        //  Append device data into map to be displayed on scanning qr code.
        qrcodeDataMap.put("Device Name: ",deviceOwnerDetails.get().getDeviceName());
        qrcodeDataMap.put("Device Type: ",deviceOwnerDetails.get().getDeviceType());
        qrcodeDataMap.put("Device Model: ",deviceOwnerDetails.get().getDeviceBrand());
        qrcodeDataMap.put("Coupon Link: ", "https://www.dominos.co.uk/blog/vouchers/");

        if (recycle) {
            qrcodeDataMap.put("Refferal Charges: ", refferalCharges);
        }

        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.enable(SerializationFeature.INDENT_OUTPUT);

        String qrcodeDataString = objectMapper.writeValueAsString(qrcodeDataMap);

        // Generate qr code containing device data
        byte[] qrCodeImage = qrCodeGenerator.generateQRCode(qrcodeDataString);

        // send qr code image as http response
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=qr.png")
                .contentType(MediaType.IMAGE_PNG)
                .body(qrCodeImage);
    }

}
