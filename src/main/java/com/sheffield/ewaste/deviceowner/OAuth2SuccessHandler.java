package com.sheffield.ewaste.deviceowner;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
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

        OAuth2User oauthUser = oauthToken.getPrincipal();
        Map<String, Object> attrs = oauthUser.getAttributes();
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
                    .password("")
                    .state(true)
                    .build();
            deviceOwnerRepository.save(user);
            log.info("New OAuth2 user saved: {}", user);
        } else {
            log.info("OAuth2 user already exists: {}", email);
        }
        HttpSession session = request.getSession();
        session.setAttribute("userId", user.getDeviceOwnerId());
        session.setAttribute("username", user.getUsername());
        session.setAttribute("firstName", user.getFirstName());
        session.setAttribute("lastName", user.getLastName());

        response.sendRedirect("https://ewaste.cc");
    }
}