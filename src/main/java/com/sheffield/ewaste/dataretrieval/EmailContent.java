package com.sheffield.ewaste.dataretrieval;

/**
 * this the class more like data retrieval entity, however, it not write into database,
 * so just keep the current name
 */
public class EmailContent {
    private String emailTo;
    private String chargeAmount;
    private String dataType;
    private String dataSize;
    private String dataDuration;
    private String secureLink = "https://www.google.com";

    public EmailContent(String emailTo,
                        String chargeAmount,
                        String dataType,
                        String dataSize,
                        String dataDuration,
                        String secureLink) {
        this.emailTo = emailTo;
        this.chargeAmount = chargeAmount;
        this.dataType = dataType;
        this.dataSize = dataSize;
        this.dataDuration = dataDuration;
        this.secureLink = secureLink;
    }

    public String getEmailTo() {
        return emailTo;
    }

    public String emailContent() {
        return String.format("Dear Customer,%n%n" +
                        "Thank you for using our data retrieval service.%n%n" +
                        "Your subscribed data duration: %s%n" +
                        "Data storage type: %s%n" +
                        "Data storage capacity: %s%n" +
                        "Payment amount: £%s%n%n" +
                        "You can access your data at: %s%n%n" +
                        "Best regards,%n" +
                        "eWaste Team",
                dataDuration, dataType, dataSize, chargeAmount, secureLink);
    }

    public String emailSubject() {
        return "Payment confirmation - Data Retrieval Service";
    }
}
