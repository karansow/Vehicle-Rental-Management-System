package com.vehicle_rental.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "vehicle_categories")
public class VehicleCategory {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

@Column(name = "name")
private String name;

@Column(name = "category_name")
private String categoryName;

private String description;

public VehicleCategory() {
}

public Long getId() {
    return id;
}

public void setId(Long id) {
    this.id = id;
}

public String getName() {
    return name;
}

public void setName(String name) {
    this.name = name;
    this.categoryName = name;
}

public String getCategoryName() {
    return categoryName;
}

public void setCategoryName(String categoryName) {
    this.categoryName = categoryName;
    this.name = categoryName;
}

public String getDescription() {
    return description;
}

public void setDescription(String description) {
    this.description = description;
}

}