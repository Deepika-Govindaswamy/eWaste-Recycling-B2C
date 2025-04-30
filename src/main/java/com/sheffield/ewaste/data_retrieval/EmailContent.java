package com.sheffield.ewaste.data_retrieval;

public class EmailContent {
    private String emailFrom;
    private String emailTo;
    private String subject;
    private String chargeAmount;
    private String dataType;
    private String dataSize;
    private String dataDuration;
    private String secureLink;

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
                        "Your subscribed data duration is : %s%n" +
                        "Data storage type: %s%n" +
                        "Data storage capacity: %s%n" +
                        "You can access it from : %s.%n%n" +
                        "Best regards,%neWaste Team",
                dataDuration, dataType, dataSize, secureLink);
    }

    public String emailSubject() {
        return "Payment of of data retrieval success.";
    }
}
