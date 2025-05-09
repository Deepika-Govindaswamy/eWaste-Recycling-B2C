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

    @GetMapping("/login/google")
    public ResponseEntity<Void> redirectToGoogle() {
        return ResponseEntity.status(HttpStatus.FOUND)
                .header(HttpHeaders.LOCATION, "/oauth2/authorization/google")
                .build();
    }

    @GetMapping("/login/github")
    public ResponseEntity<Void> redirectToGithub() {
        return ResponseEntity.status(HttpStatus.FOUND)
                .header(HttpHeaders.LOCATION, "/oauth2/authorization/github")
                .build();
    }

    @GetMapping("/oauth2/redirect")
    public ResponseEntity<Void> handleOAuth2Login(Principal principal, HttpSession session) {
        if (!(principal instanceof OAuth2AuthenticationToken oauthToken)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        Map<String, Object> attrs = oauthToken.getPrincipal().getAttributes();
        String registrationId = oauthToken.getAuthorizedClientRegistrationId();

        String email = null;
        String username = "";
        String firstName = "";
        String lastName = "";

        long count = deviceOwnerRepository.count() + 1;

        if ("google".equalsIgnoreCase(registrationId)) {
            email = (String) attrs.get("email");
            username = email != null && email.contains("@")
                    ? email.substring(0, email.indexOf("@"))
                    : "google_user_" + count;
            firstName = "Bruce" + count;
            lastName = "Wayne" + count;
        } else if ("github".equalsIgnoreCase(registrationId)) {
            String githubLogin = (String) attrs.getOrDefault("login", "github_user_" + count);
            String githubId = String.valueOf(attrs.getOrDefault("id", System.currentTimeMillis()));
            email = "github_" + githubId + "@github.fake";
            username = githubLogin;
            firstName = "Bruce" + count;
            lastName = "Wayne" + count;
        }

        DeviceOwnerEntity user = deviceOwnerRepository.findByEmail(email).orElse(null);

        if (user == null) {
            user = DeviceOwnerEntity.builder()
                    .email(email)
                    .username(username)
                    .firstName(firstName)
                    .lastName(lastName)
                    .password("") // OAuth 登录不需要密码
                    .state(true)
                    .build();

            deviceOwnerRepository.save(user);
            log.info("New OAuth2 user saved: {}", user);
        } else {
            log.info("OAuth2 user already exists: {}", email);
        }

        // 设置 session 属性
        session.setAttribute("userId", user.getDeviceOwnerId());
        session.setAttribute("username", user.getUsername());
        session.setAttribute("firstName", user.getFirstName());
        session.setAttribute("lastName", user.getLastName());

        HttpHeaders headers = new HttpHeaders();
        headers.setLocation(URI.create("https://ewaste.cc/"));
        return new ResponseEntity<>(headers, HttpStatus.FOUND);
    }
}