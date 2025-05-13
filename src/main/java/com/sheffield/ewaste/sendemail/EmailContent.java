package com.sheffield.ewaste.sendemail;

import lombok.Data;

@Data
public class EmailContent {

    public enum EmailType {
        SUBSCRIPTION, SECURE_LINK
    }

    private String emailTo;
    private String firstName;
    private String lastName;
    private String secureLink;
    private EmailType type;

    public static EmailContent subscription(String emailTo, String firstName, String lastName) {
        EmailContent content = new EmailContent();
        content.emailTo = emailTo;
        content.firstName = firstName;
        content.lastName = lastName;
        content.type = EmailType.SUBSCRIPTION;
        return content;
    }

    public static EmailContent secureLink(String emailTo, String secureLink) {
        EmailContent content = new EmailContent();
        content.emailTo = emailTo;
        content.secureLink = secureLink;
        content.type = EmailType.SECURE_LINK;
        return content;
    }

    public String getSubject() {
        return switch (type) {
            case SUBSCRIPTION -> "Subscription Confirmation - eWaste";
            case SECURE_LINK -> "Secure Data Retrieval Link - eWaste";
        };
    }

    public String getBody() {
        return switch (type) {
            case SUBSCRIPTION -> String.format("""
                    Dear %s %s,

                    Thank you for subscribing to eWaste.
                    We will keep you informed about future updates.

                    Visit our homepage: https://ewaste.cc/

                    Best regards,
                    eWaste Team
                    """, firstName, lastName);

            case SECURE_LINK -> String.format("""
                    Dear Customer,

                    Thank you for choosing eWaste.

                    Please keep this secure link safe. You can retrieve your data before expiration using the link below:

                    %s

                    Best regards,
                    eWaste Team
                    """, secureLink);
        };
    }
}