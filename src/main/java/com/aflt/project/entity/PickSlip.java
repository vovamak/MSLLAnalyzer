package com.aflt.project.entity;

import com.aflt.part.entity.Part;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "pick_slips", schema = "project")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = {"project", "part"})

public class PickSlip {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pick_slip_id")
    private Long id;
    @Column(name = "pick_slip_no", nullable = false, length = 50)
    private String pickSlipNumber;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id", nullable = false)
    private MaintenanceProject project;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "part_id", nullable = false)
    private Part part;
    @Column(name = "actual_part_no", nullable = false, length = 50)
    private String actualPartNumber;
    @Column(name = "batch_no", length = 50)
    private String batchNumber;
    @Column(name = "quantity", nullable = false)
    private Double quantity;
    @Column(name = "owner", length = 100)
    private String owner;
    @Column(name = "remarks", columnDefinition = "TEXT")
        private String remarks;
        @CreationTimestamp
        @Column(name = "created_at", nullable = false, updatable = false)
        private LocalDateTime createdAt;
        // equals и hashCode только по id для корректной работы с JPA/Hibernate
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            PickSlip pickSlip = (PickSlip) o;
            return id != null && Objects.equals(id, pickSlip.id);
        }
        @Override
        public int hashCode() {
            return getClass().hashCode();
        }

        // Бизнес-методы


    }
