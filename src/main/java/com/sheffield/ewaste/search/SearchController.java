package com.sheffield.ewaste.search;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Device value, forgive me, it is so hard to avoid identity or class and give it a new relevant name can indicate the
 * device is current/rare/recycle/unknown :->
 *
 * The class is a controller to handle different value of device and return suggestion, for instance,
 * the current device can return a list of expecting value
 */
@RestController
@RequestMapping("/device_suggestion")
public class SearchController {
    @Autowired
    private GoogleSearchService googleSearchService;

    /**
     * the url and what entity what field will return is still to be determined, so I put string here
     * @return a suggestion about rare devices
     */
    @GetMapping("value/rare")
    public String deviceRareMessage(){
        String rareMessage = "You can sell you rare devices in below list (list to be determined)";
        return rareMessage;
    }

    /**
     * get user device info and search in google custom search api
     * @param deviceName device information
     * @return list of result
     */
    @GetMapping("/value/current")
    public ResponseEntity<String> searchDevices(@RequestParam("deviceName") String deviceName) {
        try{
            return ResponseEntity.ok(googleSearchService.search(deviceName));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}
