package com.sheffield.ewaste.Entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Getter
@Setter
@Entity
@Table (name = "Device_Owner")
public class DeviceOwnerEntity {

    @Id
    @GeneratedValue
    private Integer deviceOwnerId;

    private String firstName;

    private String lastName;

    private String username;

    private String password;

    private String email;

    @OneToMany(mappedBy = "deviceOwner", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<DeviceEntity> devices;
}
