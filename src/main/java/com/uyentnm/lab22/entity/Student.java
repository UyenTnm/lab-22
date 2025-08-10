package com.uyentnm.lab22.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "student_lab")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String phone;
    private String email;
    private String address;
}
