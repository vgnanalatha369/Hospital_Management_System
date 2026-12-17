package com.example.hospital.model;
    import jakarta.persistence.*;
    import com.fasterxml.jackson.annotation.JsonIgnore;
    import lombok.Getter;
    import lombok.Setter;
    import java.math.BigDecimal;
    import java.time.*;
    import java.util.*;
    @Entity @Table(name="medical_records")
    @Getter @Setter
    public class MedicalRecord {

@Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long recordId;
@ManyToOne(optional=false) @JoinColumn(name="patient_id") private Patient patient;
@ManyToOne(optional=false) @JoinColumn(name="doctor_id") private Doctor doctor;
@OneToOne(optional=false) @JoinColumn(name="appointment_id",unique=true) private Appointment appointment;
@Column(columnDefinition="TEXT") private String symptoms;
@Column(columnDefinition="TEXT") private String diagnosis;
@Column(columnDefinition="TEXT") private String prescription;
@Column(columnDefinition="TEXT") private String notes;
private LocalDateTime recordDate;
@PrePersist void created(){if(recordDate==null)recordDate=LocalDateTime.now();}

    }
