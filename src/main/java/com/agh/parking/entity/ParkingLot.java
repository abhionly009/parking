package com.agh.parking.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "ParkingLot",
uniqueConstraints = {
        @UniqueConstraint(name = "lot_name_unique",
        columnNames = {"lot_name"}
        )
}
)
public class ParkingLot extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name = "lot_name")
    private String name;
    private String address;
}
