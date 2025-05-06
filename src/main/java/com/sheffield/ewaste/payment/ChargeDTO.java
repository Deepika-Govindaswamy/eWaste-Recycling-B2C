package com.sheffield.ewaste.payment;

import com.stripe.model.Charge;

/**
 * wrap information so front end able to read
 */
public class ChargeDTO {
    private String id;
    private double amount;
    private String currency;
    private String status;
    private long created;
    private boolean paid;

    public double getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }

    public String getStatus() {
        return status;
    }

    public long getCreated() {
        return created;
    }

    public boolean isPaid() {
        return paid;
    }


    public ChargeDTO(Charge charge) {
        this.id = charge.getId();
        this.amount = charge.getAmount() / 100.0; // convert to correct number
        this.currency = charge.getCurrency();
        this.status = charge.getStatus();
        this.created = charge.getCreated();
        this.paid = charge.getPaid();
    }

    public String getId() {
        return id;
    }

}