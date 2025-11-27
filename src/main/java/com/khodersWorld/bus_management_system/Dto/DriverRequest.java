package com.khodersWorld.bus_management_system.Dto;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
@Getter
@Setter
@RequiredArgsConstructor
public class DriverRequest {
    String firstName;
    String middleName;
    String surname;
    LocalDate dateCreated;
}
