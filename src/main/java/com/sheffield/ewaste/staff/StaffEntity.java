package com.sheffield.ewaste.staff;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "Staff")

public class StaffEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String id;

    private String name;

    private String password;

    private Boolean userManagement;

    private Boolean deviceManagement;

    private Boolean orderManagement;

    private Boolean pageManagement;

    private Boolean state;

}

