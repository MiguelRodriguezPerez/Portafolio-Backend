package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.Builder;
import lombok.Data;

@Data
@Entity
@Builder
public class BrowserRegister {

    @Id
    private Long id;

    private String horaRegistro;
    
    @Enumerated(EnumType.STRING)
    private DeviceType deviceType;

    private boolean userClickedOnCvButton;
}
