package com.sheffield.ewaste.dataretrieval;

/**
 * Represents the content of an email confirmation for data retrieval payment.
 * This class is not persisted to a database.
 */
public class EmailContent {
    private final String emailTo;
    private final String chargeAmount;
    private final String dataType;
    private final String dataSize;
    private final String dataDuration;
    private final String secureLink;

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
        this.secureLink = secureLink != null ? secureLink : "https://www.google.com";
    }

    public String getEmailTo() {
        return emailTo;
    }

    public String getChargeAmount() {
        return chargeAmount;
    }

    public String getDataType() {
        return dataType;
    }

    public String getDataSize() {
        return dataSize;
    }

    public String getDataDuration() {
        return dataDuration;
    }

    public String getSecureLink() {
        return secureLink;
    }

    public String getEmailSubject() {
        return "Payment Confirmation - Data Retrieval Service";
    }

    public String getEmailBody() {
        return String.format("""
                Dear Customer,

                Thank you for using our data retrieval service.

                Your subscribed data duration: %s
                Data storage type: %s
                Data storage capacity: %s
                Payment amount: £%s

                You can access your data at: %s

                Best regards,
                eWaste Team
                """, dataDuration, dataType, dataSize, chargeAmount, secureLink);
    }
}