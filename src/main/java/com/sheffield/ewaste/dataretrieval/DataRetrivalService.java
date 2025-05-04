package com.sheffield.ewaste.dataretrieval;

import org.springframework.stereotype.Service;

@Service
public class DataRetrivalService {
    public float calculatePrice(String dataType, String dataSize, String storageDuration) {
        float price = 0.0f;
        
        switch (dataType) {
            case "Full Backup":
                price += 10.0f;
                break;
            case "Files":
                price += 15.0f;
                break;
            case "Media":
                price += 60.0f;
                break;
            default:
                break;
        }
        
        switch (dataSize) {
            case "Small":
                price += 10.0f;
                break;
            case "Medium":
                price += 15.0f;
                break;
            case "Large":
                price += 25.0f;
                break;
            case "Huge":
                price += 60.0f;
                break;
            default:
                break;
        }
        
        switch (storageDuration) {
            case "Standard":
                price += 5.0f;
                break;
            case "Express":
                price += 10.0f;
                break;
            case "Longer":
                price += 25.0f;
                break;
            case "Longest":
                price += 60.0f;
                break;
            default:
                break;
        }
        
        return price;
    }


} 