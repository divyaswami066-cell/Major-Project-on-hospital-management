package com.example.hospital.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name="departments", uniqueConstraints=@UniqueConstraint(name="uk_department_name", columnNames="department_name"))
public class Department {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 @Column(name="department_id")
 private Long departmentId;
 @NotBlank @Size(max=100) @Column(name="department_name", nullable=false, length=100)
 private String departmentName;
 @Column(columnDefinition="TEXT") private String description;
 @Column(name="floor_number") private Integer floorNumber;
 @Enumerated(EnumType.STRING) @Column(name="department_status", nullable=false, length=20)
 private DepartmentStatus departmentStatus=DepartmentStatus.ACTIVE;
 public Long getDepartmentId(){return departmentId;} public void setDepartmentId(Long v){departmentId=v;}
 public String getDepartmentName(){return departmentName;} public void setDepartmentName(String v){departmentName=v;}
 public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public Integer getFloorNumber(){return floorNumber;} public void setFloorNumber(Integer v){floorNumber=v;}
 public DepartmentStatus getDepartmentStatus(){return departmentStatus;} public void setDepartmentStatus(DepartmentStatus v){departmentStatus=v;}
}
