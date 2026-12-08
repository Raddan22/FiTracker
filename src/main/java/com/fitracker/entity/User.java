package com.fitracker.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    private String firstName;

    @Enumerated(EnumType.STRING)
    private Role role;

    @Enumerated(EnumType.STRING)
    private AgeCategory ageCategory;

    @Enumerated(EnumType.STRING)
    private HealthStatus healthStatus;

    @Enumerated(EnumType.STRING)
    private FitnessGoal fitnessGoal;

    private Double height;
    private Double weight;

    private boolean isBlocked = false; // Для блокування користувача адміном
}