package com.busticket.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Entity
@Table(name = "buses")
@Data
public class Bus {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Biển số xe không được để trống")
    @Column(unique = true, nullable = false)
    private String plateNumber;

    @NotBlank(message = "Vui lòng chọn loại xe")
    private String busType;

    @Min(value = 10, message = "Xe phải có ít nhất 10 ghế")
    private Integer totalSeats;

    @NotBlank(message = "Tên tài xế không được để trống")
    private String driverName;
}
