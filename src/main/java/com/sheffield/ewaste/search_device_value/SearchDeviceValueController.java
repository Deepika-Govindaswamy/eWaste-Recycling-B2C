package com.sheffield.ewaste.search_device_value;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Device value, indicate the
 * device is current/rare/recycle/unknown
 *
 * The class is a controller to handle different value of device and return suggestion, for instance,
 * the current device can return a list of expecting value
 */
@RestController
@RequestMapping("/device_suggestion")
public class SearchDeviceValueController {
    @Autowired
    private SearchDeviceValueService searchDeviceValueService;

    /**
     * get user device info and search in google custom search api
     * https://developers.google.com/custom-search/docs/element#supported_attributes
     * @param deviceName device information
     * @return list of result
     */
    @GetMapping("/value/rare")
    public ResponseEntity<List<SearchDeviceValueResult>> searchDevices(
            @RequestParam(value = "deviceName", required = false) String deviceName,
            @RequestParam(value = "deviceType", required = false) String deviceType,
            @RequestParam(value = "deviceClassification", required = false) String deviceClassification
    ) {
        try{
            String keyWord = buildSearchQuery(deviceName, deviceType, deviceClassification);

            if(searchDeviceValueService.search(keyWord).isEmpty()){
                return ResponseEntity.notFound().build();
            }

            return ResponseEntity.ok(searchDeviceValueService.search(keyWord));
        } catch (Exception e) {
            /**404
             *
             */
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * build the string used to search
     * @param deviceName device information
     * @param deviceType device information
     * @param deviceClassification device information
     * @return keyword to search
     */
    private String buildSearchQuery(
            String deviceName,
            String deviceType,
            String deviceClassification) {
        return Stream.of(
                deviceName,
                deviceType,
                deviceClassification
        )
                .filter(Objects::nonNull) //filter the part is null
                .collect(Collectors.joining(" ")); //connect using space
    }
}
