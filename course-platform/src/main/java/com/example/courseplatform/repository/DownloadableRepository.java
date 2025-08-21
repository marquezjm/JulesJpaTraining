package com.example.courseplatform.repository;

import com.example.courseplatform.model.Downloadable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DownloadableRepository extends JpaRepository<Downloadable, Long> {
}
