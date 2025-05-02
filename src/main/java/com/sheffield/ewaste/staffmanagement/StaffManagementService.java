package com.sheffield.ewaste.staffmanagement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class StaffManagementService {

    private final StaffRepository staffRepository;
    private final AdminRepository adminRepository;

    /**
     * Constructor with dependency injection
     * @param staffRepository repository for Staff entity operations
     * @param adminRepository repository for Admin entity operations
     */
    @Autowired
    public StaffManagementService(StaffRepository staffRepository, AdminRepository adminRepository) {
        this.staffRepository = staffRepository;
        this.adminRepository = adminRepository;
    }

    /**
     * Validates if an admin exists and has staff management permission
     * @param adminId the ID of the admin to validate
     * @return the AdminEntity if validation is successful, otherwise return "null"
     */
    private AdminEntity validateAdmin(String adminId) {
        AdminEntity admin = adminRepository.findById(adminId).orElse(null);
        if (admin == null || !admin.getStaffManagement()) {
            return null;
        }
        return admin;
    }

    /**
     * Get all staff members
     * @param adminId
     * @return list of all staff members, empty list if admin has no permission
     */
    public List<StaffEntity> getAllStaff(String adminId) {
        if (validateAdmin(adminId) == null) {
            return new ArrayList<>();
        }
        
        return staffRepository.findAll();
    }

    /**
     * Create a new staff account
     * @param adminId the ID of the admin creating the staff account
     * @param staffId the auto-generated id of the new staff
     * @param name the name of the new staff
     * @param password the password of the new staff
     * @return the created StaffEntity if successful, null if admin not found or lacks permission
     */
    @Transactional
    public StaffEntity createStaff(String adminId, String staffId, String name, String password,
                                   Boolean userManagement, Boolean deviceManagement, Boolean orderManagement, Boolean pageManagement) {

        if (validateAdmin(adminId) == null) {
            return null;
        }

        StaffEntity staff = new StaffEntity();
        staff.setId(staffId);
        staff.setName(name);
        staff.setPassword(password);
        
        staff.setUserManagement(userManagement);
        staff.setDeviceManagement(deviceManagement);
        staff.setOrderManagement(orderManagement);
        staff.setPageManagement(pageManagement);

        staff.setState(true);

        return staffRepository.save(staff);
    }

    /**
     * Delete a staff account
     * @param adminId the ID of the admin deleting the staff account
     * @param staffId the ID of the staff to delete
     * @return true if deletion was successful, false otherwise
     */
    @Transactional
    public boolean deleteStaff(String adminId, String staffId) {
        if (validateAdmin(adminId) == null) {
            return false;
        }

        // Check if staff exists
        if (!staffRepository.existsById(staffId)) {
            return false;
        }

        // Delete staff
        staffRepository.deleteById(staffId);
        return true;
    }

    /**
     * Block a staff account
     * @param adminId the ID of the admin blocking the staff account
     * @param staffId the ID of the staff to block
     * @return the updated StaffEntity if successful, null otherwise
     */
    @Transactional
    public StaffEntity blockStaff(String adminId, String staffId) {
        if (validateAdmin(adminId) == null) {
            return null;
        }

        // Find staff
        StaffEntity staff = staffRepository.findById(staffId).orElse(null);
        if (staff == null) {
            return null;
        }

        // Block staff
        staff.setState(false);
        return staffRepository.save(staff);
    }

    /**
     * Unblock a staff account
     * @param adminId the ID of the admin unblocking the staff account
     * @param staffId the ID of the staff to unblock
     * @return the updated StaffEntity if successful, null otherwise
     */
    @Transactional
    public StaffEntity unblockStaff(String adminId, String staffId) {
        if (validateAdmin(adminId) == null) {
            return null;
        }

        StaffEntity staff = staffRepository.findById(staffId).orElse(null);
        if (staff == null) {
            return null;
        }

        staff.setState(true);
        return staffRepository.save(staff);
    }

    /**
     * Find staff by name and state
     * @param adminId
     * @param name the name of the staff be searched; state: the state of the staff
     * @return list of matching staff entities, empty list if none found
     */
    public List<StaffEntity> findStaffByName(String adminId, String name) {
        if (validateAdmin(adminId) == null) {
            return new ArrayList<>();
        }

        List<StaffEntity> allStaff = staffRepository.findAll();
        List<StaffEntity> result = new ArrayList<>();

        // Filter by name
        for (StaffEntity staff : allStaff) {
            boolean nameMatch = (name != null && staff.getName().contains(name));
            if (nameMatch) result.add(staff);
        }

        return result;
    }

    public List<StaffEntity> findStaffByState(String adminId, Boolean state) {
        if (validateAdmin(adminId) == null) {
            return new ArrayList<>();
        }

        List<StaffEntity> allStaff = staffRepository.findAll();
        List<StaffEntity> result = new ArrayList<>();

        // Filter by state
        for (StaffEntity staff : allStaff) {
            boolean stateMatch = (state != null && staff.getState().equals(state));
            if (stateMatch) result.add(staff);
        }

        return result;
    }

    /**
     * Update staff permissions
     * @param adminId
     * @param staffId the ID of the staff to update
     * @return the updated StaffEntity if successful, null otherwise
     */
    @Transactional
    public StaffEntity updateUserManagement(String adminId, String staffId, Boolean userManagement) {
        if (validateAdmin(adminId) == null) {
            return null;
        }

        StaffEntity staff = staffRepository.findById(staffId).orElse(null);
        if (staff == null) {
            return null;
        }

        staff.setUserManagement(userManagement);
        return staffRepository.save(staff);
    }

    @Transactional
    public StaffEntity updateDeviceManagement(String adminId, String staffId, Boolean deviceManagement) {
        if (validateAdmin(adminId) == null) {
            return null;
        }

        StaffEntity staff = staffRepository.findById(staffId).orElse(null);
        if (staff == null) {
            return null;
        }

        staff.setDeviceManagement(deviceManagement);
        return staffRepository.save(staff);
    }

    @Transactional
    public StaffEntity updateOrderManagement(String adminId, String staffId, Boolean orderManagement) {
        if (validateAdmin(adminId) == null) {
            return null;
        }

        StaffEntity staff = staffRepository.findById(staffId).orElse(null);
        if (staff == null) {
            return null;
        }

        staff.setOrderManagement(orderManagement);
        return staffRepository.save(staff);
    }

    @Transactional
    public StaffEntity updatePageManagement(String adminId, String staffId, Boolean pageManagement) {
        if (validateAdmin(adminId) == null) {
            return null;
        }

        StaffEntity staff = staffRepository.findById(staffId).orElse(null);
        if (staff == null) {
            return null;
        }

        staff.setPageManagement(pageManagement);
        return staffRepository.save(staff);
    }

    /**
     * Batch input staff from txt file
     * @param adminId
     * @param fileContent the content of the txt file
     * @return a message showing the result of batch input
     */
    @Transactional
    public String batchImportStaff(String adminId, String fileContent) {

        if (validateAdmin(adminId) == null) {
            return "Administrator does not exist or lacks permission.";
        }

        // Split the content into lines
        String[] lines = fileContent.split("\\n");
        List<StaffEntity> staffs = new ArrayList<>();
        // Use hashset to check if the line has been processed
        java.util.Set<String> processedLines = new java.util.HashSet<>();

        for (String line : lines) {
            if (line.trim().isEmpty()) {
                continue;
            }
            
            String[] parts = line.trim().split("\\s+");
            if (parts.length != 3) {
                return "The text format is incorrect. Format of each line should be: 'staffId name password'.";
            }
            
            if (!processedLines.add(line.trim())) {
                continue;
            }

            String staffId = parts[0];
            String name = parts[1];
            String password = parts[2];

            boolean exist = staffRepository
                    .findByIdAndNameAndPassword(staffId, name, password)
                    .isPresent();
            if (exist) continue;

            if (!staffId.matches("\\d+")) {
                return "The staffId can only consist of numbers.";
            }

            if (!name.matches("[a-zA-Z]+")) {
                return "The name of staff can only consist of letters.";
            }

            if (password.length() < 6 || password.length() > 20) {
                return "A password can only consist of 6 to 20 characters.";
            }

            StaffEntity staff = new StaffEntity();
            staff.setId(staffId);
            staff.setName(name);
            staff.setPassword(password);

            staff.setUserManagement(true);
            staff.setDeviceManagement(true);
            staff.setOrderManagement(true);
            staff.setPageManagement(true);
            staff.setState(true);

            staffs.add(staff);
        }

        // Just when all lines have correct format, save all staff entities in a batch
        for (StaffEntity staff : staffs) {
            staffRepository.save(staff);
        }

        return "Batch creation of staff is successful.";
    }


}