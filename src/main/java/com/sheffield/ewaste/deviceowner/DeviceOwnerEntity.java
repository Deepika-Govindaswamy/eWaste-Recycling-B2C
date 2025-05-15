package com.sheffield.ewaste.deviceowner;

import com.sheffield.ewaste.electronicdevice.DeviceEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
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
@Table(name = "device_owner")
public class DeviceOwnerEntity {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Integer deviceOwnerId;

    private String firstName;

    private String lastName;

    private String username;

    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")
    @Column(unique = true)
    private String email;

    @NotBlank(message = "Password is required", groups = PasswordRequiredGroup.class)
    @Size(min = 6, message = "Password must be at least 6 characters long", groups = PasswordRequiredGroup.class)
    private String password;

    private Boolean state = true;

    @CreationTimestamp
    @Column(updatable = false, insertable = true, name = "time-of-creation")
    private LocalDateTime createdUserAt;

    @OneToMany(mappedBy = "deviceOwner", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<DeviceEntity> devices;
}
