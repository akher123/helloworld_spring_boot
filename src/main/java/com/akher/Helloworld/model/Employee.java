package com.akher.Helloworld.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Employee")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id")
    private  Long id;
    @Column(name = "Name")
    private  String name;
    @ManyToOne
    @JoinColumn(name = "DepartmentId")
    private Department department;
    @Column(name = "Address")
    private  String address;
}
