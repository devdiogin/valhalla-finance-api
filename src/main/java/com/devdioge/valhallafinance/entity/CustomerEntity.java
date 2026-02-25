package com.devdioge.valhallafinance.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "customer")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true, nullable = false)
    private String name;
    private String legalRepresentative;
    @Column(unique = true, nullable = false)
    private String legalRepresentativeDocument;
    @Column(nullable = false)
    private String phone;
    private String email;
}
