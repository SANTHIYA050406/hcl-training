
package com.vehicle_service.vehicle_service.jobcard.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "job_complaints")
@Getter
@Setter
@NoArgsConstructor
public class JobComplaint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "complaint_id")
    private Long complaintId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "job_card_id", nullable = false)
    private JobCard jobCard;

    @Column(name = "complaint_description", nullable = false, length = 500)
    private String complaintDescription;

    @Column(name = "diagnosis", length = 500)
    private String diagnosis;

    @Column(name = "complaint_status", nullable = false, length = 30)
    private String complaintStatus = "PENDING";
}
