package com.sheffield.ewaste.DeviceOwner.LoginAndRegister;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class UserRegistrationDto {

    private String firstName;

    private String lastName;

    private String username;

    private String password;

    private String email;

    private Boolean state = true;
}
