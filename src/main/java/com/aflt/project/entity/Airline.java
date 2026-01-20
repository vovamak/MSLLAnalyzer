package com.aflt.project.entity;

import com.aflt.project.enums.Customer;
import jakarta.persistence.*;
import lombok.*;

import java.util.Date;
import java.util.List;

@Entity
@Table(name = "airlines", schema = "project")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "projects")
@EqualsAndHashCode(exclude = "projects")
public class Airline {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "tail_number", nullable = false, unique = true)
    private String tailNumber;
    @Column(name = "description", nullable = false)
    private String description;
    @Enumerated(EnumType.STRING)
    @Column(name = "customer", nullable = false)
    private Customer customer;
    @OneToMany(fetch = FetchType.LAZY, mappedBy = "airline")
    private List<MaintenanceProject> projects;
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_at")
    private Date createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = new Date();
    }

    public static Airline getAirlineByTeilNumber(String tailNumber, List<Airline> airlines) {
        Airline airline = new Airline();
        for (int i = 0; i < airlines.size(); i++) {
            if (tailNumber.equals(airlines.get(i).getTailNumber())) airline = airlines.get(i);
        }
        return airline;
    }

}

