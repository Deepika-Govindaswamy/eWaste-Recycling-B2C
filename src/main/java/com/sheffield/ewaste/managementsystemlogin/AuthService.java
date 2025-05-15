package com.sheffield.ewaste.managementsystemlogin;

import com.sheffield.ewaste.staffmanagement.AdminEntity;
import com.sheffield.ewaste.staffmanagement.AdminRepository;
import com.sheffield.ewaste.staffmanagement.StaffEntity;
import com.sheffield.ewaste.staffmanagement.StaffRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Authentication service: implement login verification and password modification functions
 */
@Service
public class AuthService {

    @Autowired
    private StaffRepository staffRepository;

    @Autowired
    private AdminRepository adminRepository;

    /**
     * Login verification, call the corresponding roles according to the login request Repository
     * @param loginRequest login request data
     * @return LoginResponse is returned if the login is successful, and null is returned if the login fails.
     */
    public LoginResponse login(LoginRequest loginRequest) {
        if ("admin".equalsIgnoreCase(loginRequest.getRole())) {
            Optional<AdminEntity> adminOpt = adminRepository.findByName(loginRequest.getName());
            if (adminOpt.isPresent() && adminOpt.get().getPassword().equals(loginRequest.getPassword())) {
                AdminEntity admin = adminOpt.get();
                LoginResponse response = new LoginResponse();
                response.setId(admin.getId());
                response.setName(admin.getName());
                response.setRole("admin");
                // Fill in the password field
                response.setPassword(admin.getPassword());
                response.setUserManagement(admin.getUserManagement());
                response.setDeviceManagement(admin.getDeviceManagement());
                response.setOrderManagement(admin.getOrderManagement());
                response.setPageManagement(admin.getPageManagement());
                response.setStaffManagement(admin.getStaffManagement());
                response.setAuthorityManagement(admin.getAuthorityManagement());
                response.setStatisticManagement(admin.getStatisticManagement());
                return response;
            }
        } else if ("staff".equalsIgnoreCase(loginRequest.getRole())) {
            Optional<StaffEntity> staffOpt = staffRepository.findByName(loginRequest.getName());
            if (staffOpt.isPresent() && staffOpt.get().getPassword().equals(loginRequest.getPassword())) {
                StaffEntity staff = staffOpt.get();
                LoginResponse response = new LoginResponse();
                response.setId(staff.getId());
                response.setName(staff.getName());
                response.setRole("staff");
                // Fill in the password field
                response.setPassword(staff.getPassword());
                response.setUserManagement(staff.getUserManagement());
                response.setDeviceManagement(staff.getDeviceManagement());
                response.setOrderManagement(staff.getOrderManagement());
                response.setPageManagement(staff.getPageManagement());
                return response;
            }
        }
        return null;
    }

    /**
     * Change password: After judging based on the role, verify whether the old password is correct. If correct, update it to the new password
     * @param request Password change request data
     * @return Return true if the change is successful, otherwise return false
     */
    public boolean changePassword(PasswordChangeRequest request) {
        if ("admin".equalsIgnoreCase(request.getRole())) {
            Optional<AdminEntity> adminOpt = adminRepository.findById(request.getId());
            if (adminOpt.isPresent() && adminOpt.get().getPassword().equals(request.getOldPassword())) {
                AdminEntity admin = adminOpt.get();
                admin.setPassword(request.getNewPassword());
                adminRepository.save(admin);
                return true;
            }
        } else if ("staff".equalsIgnoreCase(request.getRole())) {
            Optional<StaffEntity> staffOpt = staffRepository.findById(request.getId());
            if (staffOpt.isPresent() && staffOpt.get().getPassword().equals(request.getOldPassword())) {
                StaffEntity staff = staffOpt.get();
                staff.setPassword(request.getNewPassword());
                staffRepository.save(staff);
                return true;
            }
        }
        return false;
    }
}
