package com.example.hospital.model;
    import jakarta.persistence.*;
    import com.fasterxml.jackson.annotation.JsonIgnore;
    import lombok.Getter;
    import lombok.Setter;
    import java.math.BigDecimal;
    import java.time.*;
    import java.util.*;
    @Entity @Table(name="payments")
    @Getter @Setter
    public class Payment {

@Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long paymentId;
@ManyToOne(optional=false) @JoinColumn(name="patient_id") private Patient patient;
@ManyToOne(optional=false) @JoinColumn(name="appointment_id") private Appointment appointment;
@Column(precision=10,scale=2,nullable=false) private BigDecimal amount;
@Column(length=30) private String paymentMethod;
@Column(length=30) private String paymentStatus;
private LocalDateTime transactionDate;
@PrePersist void created(){if(transactionDate==null)transactionDate=LocalDateTime.now();if(paymentStatus==null)paymentStatus="PENDING";}

    }
