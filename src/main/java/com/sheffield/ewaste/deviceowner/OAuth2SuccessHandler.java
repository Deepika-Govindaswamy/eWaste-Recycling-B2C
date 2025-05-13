package com.sheffield.ewaste.deviceowner;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
public class OAuth2SuccessHandler implements AuthenticationSuccessHandler {

    private final DeviceOwnerRepository deviceOwnerRepository;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication) throws IOException, ServletException {

        if (!(authentication instanceof OAuth2AuthenticationToken oauthToken)) {
            response.sendRedirect("/login?error");
            return;
        }

        Map<String, Object> attributes = oauthToken.getPrincipal().getAttributes();
        String registrationId = oauthToken.getAuthorizedClientRegistrationId();

        String email = null;
        String username;
        String firstName;
        String lastName;

        long count = deviceOwnerRepository.count() + 1;

        if ("google".equalsIgnoreCase(registrationId)) {
            email = (String) attributes.get("email");
            username = email != null && email.contains("@") ? email.substring(0, email.indexOf("@")) : "google_user_" + count;
        } else if ("github".equalsIgnoreCase(registrationId)) {
            String githubLogin = (String) attributes.getOrDefault("login", "github_user_" + count);
            String githubId = String.valueOf(attributes.getOrDefault("id", System.currentTimeMillis()));
            email = "github_" + githubId + "@github.fake";
            username = githubLogin;
        } else {
            response.sendRedirect("/login?error");
            return;
        }

        firstName = "Bruce" + count;
        lastName = "Wayne" + count;

        DeviceOwnerEntity user = deviceOwnerRepository.findByEmail(email).orElse(null);

        if (user == null) {
            user = DeviceOwnerEntity.builder()
                    .email(email)
                    .username(username)
                    .firstName(firstName)
                    .lastName(lastName)
                    .password(null)
                    .state(true)
                    .build();
            deviceOwnerRepository.save(user);
            log.info("New OAuth user created: {}", email);
        } else {
            log.info("OAuth user login: {}", email);
        }

        HttpSession session = request.getSession();
        session.setAttribute("userId", user.getDeviceOwnerId());
        session.setAttribute("username", user.getUsername());

        response.sendRedirect("https://ewaste.cc");
    }
}