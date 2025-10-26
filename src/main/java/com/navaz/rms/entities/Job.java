package com.navaz.rms.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Setter
@Getter
@Entity
@Table(name = "jobs")
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "title")
    private String title;

    @Column(name = "description")
    private String description;

    @Column(name = "posted_on", insertable = false, updatable = false )
    private LocalDateTime postedOn;

    @Column(name = "total_applications")
    private int totalApplications;

    @Column(name = "company_name")
    private String companyName;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "posted_by")
    private User user;

    @ManyToMany(mappedBy = "jobs")
    private Set<Profile> applicants = new HashSet<>();

}
