package com.khodersWorld.bus_management_system.controllers;

import com.khodersWorld.bus_management_system.Dto.DriverRequest;
import com.khodersWorld.bus_management_system.service.DriverService;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/driver")
@RequiredArgsConstructor
@Getter
@Setter

public class DriverController {
    private final DriverService driverService;
    
  @PostMapping("/create")
    public void createDriver(@RequestBody DriverRequest driverRequest) {
      driverService.createNewDriver(driverRequest);
  }
}
