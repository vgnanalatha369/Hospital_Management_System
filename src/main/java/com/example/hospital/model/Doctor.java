package com.example.hospital.model;
    import jakarta.persistence.*;
    import com.fasterxml.jackson.annotation.JsonIgnore;
    import lombok.Getter;
    import lombok.Setter;
    import java.math.BigDecimal;
    import java.time.*;
    import java.util.*;
    @Entity @Table(name="doctors")
    @Getter @Setter
    public class Doctor {

@Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long doctorId;
@Column(nullable=false,length=100) private String doctorName;
@Column(unique=true,length=100) private String email;
@Column(length=15) private String phone;
@Column(length=100) private String specialization;
@Column(length=100) private String qualification;
@Column(precision=10,scale=2) private BigDecimal consultationFee;
@ManyToOne(optional=false) @JoinColumn(name="department_id") private Department department;
@Column(length=20) private String availabilityStatus;
@OneToMany(mappedBy="doctor") @JsonIgnore private List<Appointment> appointments=new ArrayList<>();
@OneToMany(mappedBy="doctor") @JsonIgnore private List<MedicalRecord> medicalRecords=new ArrayList<>();

    }
