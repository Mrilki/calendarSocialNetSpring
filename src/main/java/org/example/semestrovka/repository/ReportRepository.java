package org.example.semestrovka.repository;

import org.example.semestrovka.models.Report;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReportRepository extends JpaRepository<Report, Long> {
}
