package com.ids.demo_project.repository;

import com.ids.demo_project.model.StatusModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StatusRepository extends JpaRepository<StatusModel, Integer> {
}
