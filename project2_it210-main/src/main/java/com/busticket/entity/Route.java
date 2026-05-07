package com.busticket.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "routes")
@Data
public class Route {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "departure_id", nullable = false)
    private Location departure;

    @ManyToOne
    @JoinColumn(name = "arrival_id", nullable = false)
    private Location arrival;

    private Double distance;
}