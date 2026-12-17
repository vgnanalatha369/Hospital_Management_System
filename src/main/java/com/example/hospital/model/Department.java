package com.example.hospital.model;
    import jakarta.persistence.*;
    import com.fasterxml.jackson.annotation.JsonIgnore;
    import lombok.Getter;
    import lombok.Setter;
    import java.math.BigDecimal;
    import java.time.*;
    import java.util.*;
    @Entity @Table(name="departments")
    @Getter @Setter
    public class Department {

@Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long departmentId;
@Column(nullable=false,unique=true,length=100) private String departmentName;
@Column(columnDefinition="TEXT") private String description;
private Integer floorNumber;
@Column(length=20) private String departmentStatus;
@OneToMany(mappedBy="department") @JsonIgnore private List<Doctor> doctors=new ArrayList<>();

    }
