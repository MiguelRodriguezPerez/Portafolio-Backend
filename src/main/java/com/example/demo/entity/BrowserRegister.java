package com.example.demo.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class BrowserRegister {
    @Id
    @GeneratedValue
    private Long id;
    @Column(
        columnDefinition = "DATETIME"
    )
    private LocalDateTime dateTimeRequestFirstLoad;
    @Enumerated(EnumType.STRING)
    private DeviceType deviceType;
    private boolean userClickedOnCvButton;
    private boolean userClickedOnWeavile;
    private boolean userClickedOnWorkline;
}
