//package com.sheffield.ewaste.DeviceOwner.LoginAndRegister;
//
//import com.sheffield.ewaste.DeviceOwner.DeviceOwnerEntity;
//import com.sheffield.ewaste.DeviceOwner.DeviceOwnerRepository;
//import lombok.RequiredArgsConstructor;
//import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import java.security.Principal;
//import java.util.Map;
//
//@RestController
//@RequiredArgsConstructor
//public class LoginController {
//
//    private final DeviceOwnerRepository deviceOwnerRepository;
//
//    @GetMapping("/") // <- replace this with the api endpoint for landing page /....
//    public String getUserDetails (OAuth2AuthenticationToken token) {
//
//        Map<String, Object> attrs = token.getPrincipal().getAttributes();
//
//        String email      = (String) attrs.get("email");
//        String firstName  = (String) attrs.getOrDefault("given_name", "");
//        String lastName   = (String) attrs.getOrDefault("family_name", "");
//        String username   = (String) attrs.getOrDefault("name", email); // fallback
//
//
//        DeviceOwnerEntity owner = new DeviceOwnerEntity();
//
//        owner.setFirstName(firstName);
//        owner.setLastName(lastName);
//        owner.setUsername(email);
//        owner.setEmail(email);
//
//        deviceOwnerRepository.save(owner);
//
//        return "User saved";
//
//    }
//}
//
//
////import com.sheffield.ewaste.DeviceOwner.DeviceOwnerEntity;
////import com.sheffield.ewaste.DeviceOwner.DeviceOwnerRepository;
////import lombok.RequiredArgsConstructor;
////import org.springframework.http.HttpStatus;
////import org.springframework.http.ResponseEntity;
////import org.springframework.security.core.Authentication;
////import org.springframework.security.core.annotation.AuthenticationPrincipal;
////import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
////import org.springframework.security.oauth2.core.user.OAuth2User;
////import org.springframework.web.bind.annotation.*;
////
////import java.security.Principal;
////
////@RestController
////@RequiredArgsConstructor
//////@RequestMapping("/api")
////public class LoginController {
////
////    private final DeviceOwnerRepository deviceOwnerRepository;
////
////    @RequestMapping("/userDetails")
////    public Principal userDetails(Principal principal) {
////        return principal;
////    }
////
////    @GetMapping("/user")
////    public ResponseEntity<?> getLoggedInUser(Authentication authentication) {
////
////        if (authentication == null){
////            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("You are not logged in");
////        }
////
////        if ( !(authentication.getPrincipal() instanceof OAuth2User)) {
////            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Not an OAuth2User");
////        }
////
////        OAuth2User oauth2User = (OAuth2User) authentication.getPrincipal();
////        DeviceOwnerEntity deviceOwner = new DeviceOwnerEntity();
////
////        deviceOwner.setFirstName(oauth2User.getAttribute("given_name"));
////        deviceOwner.setLastName(oauth2User.getAttribute("family_name"));
////        deviceOwner.setUsername(oauth2User.getAttribute("name"));
////        deviceOwner.setEmail(oauth2User.getAttribute("email"));
////
////        deviceOwnerRepository.save(deviceOwner);
////
////        return ResponseEntity.ok(oauth2User.getAttributes());
////    }
////}
