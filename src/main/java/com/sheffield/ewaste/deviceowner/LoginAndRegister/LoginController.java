package com.sheffield.ewaste.DeviceOwner.LoginAndRegister;

import com.sheffield.ewaste.DeviceOwner.DeviceOwnerEntity;
import com.sheffield.ewaste.DeviceOwner.DeviceOwnerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.security.Principal;
import java.util.Map;

@Slf4j
@RestController
@RequiredArgsConstructor
public class LoginController {

    private final DeviceOwnerRepository deviceOwnerRepository;


    @GetMapping("/hello") // <- replace this with the url for landing page /....
    public ResponseEntity<Void> getUserDetails (Principal principal) {

        if (!(principal instanceof OAuth2AuthenticationToken oauthToken)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        log.info("principal info: {}", principal.toString());

        Map<String, Object> attrs = oauthToken.getPrincipal().getAttributes();
        String registrationId = oauthToken.getAuthorizedClientRegistrationId();

        String email = null;
        String firstName = "";
        String lastName = "";
        String username = "";

        if ("google".equalsIgnoreCase(registrationId)) {
            email = (String) attrs.get("email");
            firstName = (String) attrs.getOrDefault("given_name", "");
            lastName = (String) attrs.getOrDefault("family_name", "");
            username = email;
        }

        else if ("github".equalsIgnoreCase(registrationId)) {
            username = (String) attrs.get("login");
            String fullName = (String) attrs.getOrDefault("name", username);
            String[] names = fullName != null ? fullName.trim().split(" ", 2) : new String[]{"", ""};
            firstName = names.length > 0 ? names[0] : "";
            lastName = names.length > 1 ? names[1] : "";
            email = "no-email-";
        }


        // Check if the user already exists
        if (!deviceOwnerRepository.existsByEmail(email)) {
            DeviceOwnerEntity newUser = DeviceOwnerEntity.builder()
                    .email(email)
                    .firstName(firstName)
                    .lastName(lastName)
                    .username(username)
                    .build();

            deviceOwnerRepository.save(newUser);
            log.info("New user saved to DB: {}", newUser);
        } else {
            log.info("User already exists: {}", email);
        }
        HttpHeaders headers = new HttpHeaders();
        headers.setLocation(URI.create("https://www.sheffield.ac.uk/"));

        return new ResponseEntity<>(headers, HttpStatus.FOUND);

    }


}


