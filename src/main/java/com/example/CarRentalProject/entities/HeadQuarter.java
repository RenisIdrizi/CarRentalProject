package com.example.CarRentalProject.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
@Table(name = "headquaters")
public class HeadQuarter {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String internetDomain;
    private String contactaddress;
    private String owner;
    @OneToMany(mappedBy = "headQuarter")
    @JsonIgnore
    List<Branch> branches;
}

