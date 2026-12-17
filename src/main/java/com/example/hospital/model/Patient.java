package com.example.hospital.model;
    import jakarta.persistence.*;
    import com.fasterxml.jackson.annotation.JsonIgnore;
    import lombok.Getter;
    import lombok.Setter;
    import java.math.BigDecimal;
    import java.time.*;
    import java.util.*;
    @Entity @Table(name="patients")
    @Getter @Setter
    public class Patient {

@Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long patientId;
@Column(nullable=false,length=100) private String patientName;
@Column(unique=true,length=100) private String email;
@Column(length=15) private String phone;
private LocalDate dateOfBirth;
@Column(length=20) private String gender;
@Column(length=5) private String bloodGroup;
@Column(length=255) private String address;
private LocalDateTime registeredAt;
@OneToMany(mappedBy="patient") @JsonIgnore private List<Appointment> appointments=new ArrayList<>();
@OneToMany(mappedBy="patient") @JsonIgnore private List<MedicalRecord> medicalRecords=new ArrayList<>();
@OneToMany(mappedBy="patient") @JsonIgnore private List<Payment> payments=new ArrayList<>();
@PrePersist void created(){if(registeredAt==null)registeredAt=LocalDateTime.now();}

    }
