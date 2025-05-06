package com.sheffield.ewaste.deviceowner;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.security.Principal;
import java.util.Map;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class ThirdPartLoginController {

    private final DeviceOwnerRepository deviceOwnerRepository;

    // 自定义 Google 登录跳转
    @GetMapping("/login/google")
    public ResponseEntity<Void> redirectToGoogle() {
        return ResponseEntity.status(HttpStatus.FOUND)
                .header(HttpHeaders.LOCATION, "/oauth2/authorization/google")
                .build();
    }

    // 自定义 GitHub 登录跳转
    @GetMapping("/login/github")
    public ResponseEntity<Void> redirectToGithub() {
        return ResponseEntity.status(HttpStatus.FOUND)
                .header(HttpHeaders.LOCATION, "/oauth2/authorization/github")
                .build();
    }

    // 登录回调统一处理
    @GetMapping("/oauth2/redirect")
    public ResponseEntity<Void> handleOAuth2Login(Principal principal, HttpSession session) {
        if (!(principal instanceof OAuth2AuthenticationToken oauthToken)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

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
            username = email != null && email.contains("@")
                    ? email.substring(0, email.indexOf("@"))
                    : "google_user";
        } else if ("github".equalsIgnoreCase(registrationId)) {
            username = (String) attrs.getOrDefault("login", "github_user");
            String fullName = (String) attrs.getOrDefault("name", username);
            String[] names = fullName.trim().split(" ", 2);
            firstName = names.length > 0 ? names[0] : "";
            lastName = names.length > 1 ? names[1] : "";
            String githubId = String.valueOf(attrs.getOrDefault("id", System.currentTimeMillis()));
            email = "github_" + githubId + "@github.fake";
        }

        DeviceOwnerEntity user = deviceOwnerRepository.findByEmail(email).orElse(null);

        if (user == null) {
            long count = deviceOwnerRepository.count();

            if (firstName.isBlank()) {
                firstName = "John" + (count + 1);
            }

            if (lastName.isBlank()) {
                lastName = "Doe" + (count + 1);
            }

            if (username.isBlank()) {
                username = email.contains("@") ? email.substring(0, email.indexOf("@")) : email;
            }

            user = DeviceOwnerEntity.builder()
                    .email(email)
                    .password("") // no password for OAuth users
                    .firstName(firstName)
                    .lastName(lastName)
                    .username(username)
                    .state(true)
                    .build();

            deviceOwnerRepository.save(user);
            log.info("New OAuth2 user saved: {}", user);
        } else {
            log.info("OAuth2 user already exists: {}", email);
        }

        session.setAttribute("userId", user.getDeviceOwnerId());

        HttpHeaders headers = new HttpHeaders();
        headers.setLocation(URI.create("https://ewaste.cc/")); // Replace with your actual frontend home
        return new ResponseEntity<>(headers, HttpStatus.FOUND);
    }
}
