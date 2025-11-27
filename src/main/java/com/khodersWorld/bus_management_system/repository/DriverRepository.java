package com.khodersWorld.bus_management_system.repository;

import com.khodersWorld.bus_management_system.entity.Driver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DriverRepository extends JpaRepository<Driver, Long> {
}
