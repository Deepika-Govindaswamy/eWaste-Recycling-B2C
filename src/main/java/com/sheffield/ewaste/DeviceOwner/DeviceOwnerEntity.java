package com.sheffield.ewaste.DeviceOwner;

import com.sheffield.ewaste.ElectronicDevice.DeviceEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table (name = "Device_Owner")
public class DeviceOwnerEntity {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Integer deviceOwnerId;

    private String firstName;

    private String lastName;

    private String username;

    private String password;

    private String email;

    private Boolean state = true;

    private String name;

    @CreationTimestamp
    @Column(updatable = false, insertable = true, name = "time-of-creation")
    private LocalDateTime createdUserAt;

    @OneToMany(mappedBy = "deviceOwner", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<DeviceEntity> devices;
}
