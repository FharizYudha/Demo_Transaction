package com.ids.demo_project.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "status")
@Data
public class StatusModel {

    @Id
    private Integer id;
    private String name;

}
