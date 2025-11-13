package com.backlogin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.backlogin.entities.Sensor;
public interface SensorRepository extends JpaRepository<Sensor, Long>{

}
