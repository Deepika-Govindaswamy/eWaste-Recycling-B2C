package com.sheffield.ewaste.Entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class StaffEntity {

    @Id
    @GeneratedValue
    private Integer staffId;

    private String name;

    private String email;

    private String phone;

}

