package com.example.hospital.model;
    import jakarta.persistence.*;
    import com.fasterxml.jackson.annotation.JsonIgnore;
    import lombok.Getter;
    import lombok.Setter;
    import java.math.BigDecimal;
    import java.time.*;
    import java.util.*;
    @Entity @Table(name="appointments", uniqueConstraints=@UniqueConstraint(columnNames={"doctor_id","appointment_date","appointment_time"}))
    @Getter @Setter
    public class Appointment {

@Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long appointmentId;
@ManyToOne(optional=false) @JoinColumn(name="patient_id") private Patient patient;
@ManyToOne(optional=false) @JoinColumn(name="doctor_id") private Doctor doctor;
private LocalDate appointmentDate;
private LocalTime appointmentTime;
@Column(columnDefinition="TEXT") private String reason;
@Column(length=30) private String status;
private LocalDateTime createdAt;
@OneToOne(mappedBy="appointment") @JsonIgnore private MedicalRecord medicalRecord;
@OneToMany(mappedBy="appointment") @JsonIgnore private List<Payment> payments=new ArrayList<>();
@PrePersist void created(){if(createdAt==null)createdAt=LocalDateTime.now();if(status==null)status="BOOKED";}

    }
