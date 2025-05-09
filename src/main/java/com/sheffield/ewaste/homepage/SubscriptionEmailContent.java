package com.sheffield.ewaste.homepage;

public class SubscriptionEmailContent {
    private String emailTo;
    private String firstName;
    private String lastName;

    public SubscriptionEmailContent(String emailTo, String firstName, String lastName) {
        this.emailTo = emailTo;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String emailSubject() {
        return "Thank You for Subscribing to eWaste";
    }

    public String emailContent() {
        return String.format("Dear %s %s,%n%n" +
                        "Thank you for subscribing to eWaste. We will notify you immediately when we have updates.%n%n" +
                        "Click the link below to visit our homepage:%n" +
                        "https://ewaste.cc%n%n" +
                        "Best regards,%n" +
                        "eWaste Team",
                firstName, lastName);
    }

    public String getEmailTo() {
        return emailTo;
    }
}
