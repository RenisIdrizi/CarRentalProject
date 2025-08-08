package com.example.CarRentalProject.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
@Table(name = "branches")
public class Branch  {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @ManyToOne
    @JoinColumn(name = "headquarter")
    private HeadQuarter headQuarter;
    private String cityAddress;
    @JsonIgnore
    @OneToMany(mappedBy = "branch")
    private List<Employee> employees;
    @JsonIgnore
    @OneToMany(mappedBy = "branch")
    private List<Car> cars;
}
