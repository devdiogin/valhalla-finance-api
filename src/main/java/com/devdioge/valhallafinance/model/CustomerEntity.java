package com.devdioge.valhallafinance.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "customer")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
public class CustomerEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String name;

    @Column(nullable = false)
    private LocalDate dateOfBirth;

    @Column(nullable = false)
    private String legalRepresentative;

    @Column(unique = true, nullable = false)
    private String legalRepresentativeDocument;

    @Column(nullable = false)
    private String phone;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private Boolean active;

    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL)
    private List<BillEntity> billings = new ArrayList<>();

    public void delete(Long id) {
        this.active = false;
    }
}
