package com.sheffield.ewaste.staffmanagement;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "Admin")

public class AdminEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)

    private String id;

    private String name;

    private String password;

    private Boolean userManagement;

    private Boolean staffManagement;

    private Boolean deviceManagement;

    private Boolean orderManagement;

    private Boolean authorityManagement;

    private Boolean pageManagement;

    private Boolean statisticManagement;

    private Boolean state;

}