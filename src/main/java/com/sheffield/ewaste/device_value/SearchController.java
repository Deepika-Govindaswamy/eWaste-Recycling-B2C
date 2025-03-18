package com.sheffield.ewaste.device_value;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Device value, indicate the
 * device is current/rare/recycle/unknown
 *
 * The class is a controller to handle different value of device and return suggestion, for instance,
 * the current device can return a list of expecting value
 */
@RestController
@RequestMapping("/device_suggestion")
public class SearchController {
    @Autowired
    private SearchService searchService;

    /**
     * the url and what entity what field will return is still to be determined, so I put string here
     * @return a suggestion about rare devices
     */
    @GetMapping("/value/rare")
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
    public ResponseEntity<List<SearchResult>> searchDevices(@RequestParam("deviceName") String deviceName) {
        try{
            if(searchService.search(deviceName).isEmpty()){
                return ResponseEntity.notFound().build();
            }

            return ResponseEntity.ok(searchService.search(deviceName));
        } catch (Exception e) {
            /**404
             *
             */
            return ResponseEntity.notFound().build();
        }
    }
}
