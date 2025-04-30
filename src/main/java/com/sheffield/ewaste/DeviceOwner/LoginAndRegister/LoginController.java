package com.sheffield.ewaste.DeviceOwner.LoginAndRegister;

import com.sheffield.ewaste.DeviceOwner.DeviceOwnerEntity;
import com.sheffield.ewaste.DeviceOwner.DeviceOwnerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class LoginController {

    private final DeviceOwnerRepository deviceOwnerRepository;

    @RequestMapping("/user")
    public Principal getLoggedInUser (Principal loggedInUser) {

        System.out.println("Logged in user: " + loggedInUser);
        // Returning the details of the logged in user
        return loggedInUser;
    }







}
