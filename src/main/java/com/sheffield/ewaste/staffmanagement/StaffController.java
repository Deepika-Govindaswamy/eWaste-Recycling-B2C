package com.sheffield.ewaste.staffmanagement;

import com.sheffield.ewaste.deviceowner.DeviceOwnerEntity;
import com.sheffield.ewaste.deviceowner.DeviceOwnerRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Yiming Li 06/03/2025
 * staff controller response the client
 */
@RestController
@RequestMapping("/staff")
public class StaffController {
    private final StaffRepository staffRepository;
    private final DeviceOwnerRepository deviceOwnerRepository;

    /**
     * constructor
     * @param staffRepository repository of staff
     */
    public StaffController(
            StaffRepository staffRepository,
            DeviceOwnerRepository deviceOwnerRepository) {
        this.staffRepository = staffRepository;
        this.deviceOwnerRepository = deviceOwnerRepository;
    }

    /**
     * in here, the idea is staff fetch all device owner
     * @param pageable pagination
     * @return user list
     */
    @GetMapping("/all-device-owners")
    public ResponseEntity<List<DeviceOwnerEntity>> fetchAllDeviceOwner(Pageable pageable){
        //desc for default better change to SortOr, to add a default option when there is no sort way
        //deviceOwnerId should be same as its entity
        Page<DeviceOwnerEntity> page = deviceOwnerRepository.findAll(
                PageRequest.of(
                        pageable.getPageNumber(),
                        pageable.getPageSize(),
                        pageable.getSortOr(Sort.by(Sort.Direction.DESC, "deviceOwnerId"))
                )
        );
        //return the location of the get
        return ResponseEntity.ok(page.getContent());
    }


}
