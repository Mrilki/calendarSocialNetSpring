package org.example.semestrovka.services;

import org.example.semestrovka.dto.ReportDto;
import org.example.semestrovka.dto.ReportForm;

import java.util.List;

public interface ReportService {
    Long addReport(ReportForm reportForm, Long postId, String name);
    List<ReportDto> getAllReports();
    void acceptReport(Long reportId);
    void rejectReport(Long reportId);
    void deleteReport(Long reportId);
}
