package com.agh.parking.entity;

import com.agh.parking.enums.VehicleType;
import jakarta.persistence.*;


@Entity
public class Vehicle extends BaseEntity{

    @Id
    @Column(name = "vehicle_id")
    private String registrationNumber;

    @Enumerated(EnumType.STRING)
    private VehicleType vehicleType;


}
