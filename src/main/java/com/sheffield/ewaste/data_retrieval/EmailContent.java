package com.sheffield.ewaste.data_retrieval;

public class EmailContent {
    private String emailFrom;
    private String emailTo;
    private String subject;
    private String chargeAmount;
    private String dataType;
    private String dataSize;
    private String dataDuration;

    public EmailContent(String emailTo,
                        String chargeAmount,
                        String dataType,
                        String dataSize,
                        String dataDuration) {
        this.emailTo = emailTo;
        this.chargeAmount = chargeAmount;
        this.dataType = dataType;
        this.dataSize = dataSize;
        this.dataDuration = dataDuration;
    }

    public String getDataDuration() {
        return dataDuration;
    }

    public void setDataDuration(String dataDuration) {
        this.dataDuration = dataDuration;
    }

    public String getDataSize() {
        return dataSize;
    }

    public void setDataSize(String dataSize) {
        this.dataSize = dataSize;
    }

    public String getDataType() {
        return dataType;
    }

    public void setDataType(String dataType) {
        this.dataType = dataType;
    }

    public String getChargeAmount() {
        return chargeAmount;
    }

    public void setChargeAmount(String chargeAmount) {
        this.chargeAmount = chargeAmount;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getEmailTo() {
        return emailTo;
    }

    public void setEmailTo(String emailTo) {
        this.emailTo = emailTo;
    }

    public String getEmailFrom() {
        return emailFrom;
    }

    public void setEmailFrom(String emailFrom) {
        this.emailFrom = emailFrom;
    }

    public String emailContent() {
        return String.format("Dear Customer,%n%n" +
                        "Thank you for using our data retrieval service.%n%n" +
                        "Your subscribed data retention period: %s%n" +
                        "Data storage type: %s%n" +
                        "Data storage capacity: %s%n%n" +
                        "Best regards,%neWaste Team",
                dataDuration, dataType, dataSize);
    }

    public String emailSubject() {
        return "Payment of of data retrieval success.";
    }
}
