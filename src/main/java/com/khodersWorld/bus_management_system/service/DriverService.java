package com.khodersWorld.bus_management_system.service;

import com.khodersWorld.bus_management_system.Dto.DriverRequest;
import com.khodersWorld.bus_management_system.entity.Driver;
import com.khodersWorld.bus_management_system.repository.DriverRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DriverService {
    private final DriverRepository driverRepository;

    public void createNewDriver(DriverRequest driverRequest){
       Driver driver = new Driver();
       driver.setFirstName(driverRequest.getFirstName());
       driver.setSurname(driverRequest.getSurname());
       driver.setMiddleName(driverRequest.getMiddleName());
       driver.setDateCreated(driverRequest.getDateCreated());

       driverRepository.save(driver);
    }
}
