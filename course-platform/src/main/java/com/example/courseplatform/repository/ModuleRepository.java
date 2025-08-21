package com.example.courseplatform.repository;

import com.example.courseplatform.model.Module;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ModuleRepository extends JpaRepository<Module, Long> {
}
