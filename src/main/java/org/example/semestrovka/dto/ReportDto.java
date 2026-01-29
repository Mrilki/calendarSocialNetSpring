package org.example.semestrovka.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.semestrovka.converters.DateConverter;
import org.example.semestrovka.models.Post;
import org.example.semestrovka.models.Report;
import org.example.semestrovka.models.User;
import org.example.semestrovka.models.enam.ReportStatus;

import java.util.List;
import java.util.stream.Collectors;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ReportDto {
    private Long id;
    private String reason;
    private String createdAt;
    private ReportStatus status;
    private User reporter;
    private Post post;

    public static ReportDto from(Report report, DateConverter formatter) {
        return ReportDto.builder()
                .id(report.getId())
                .reason(report.getReason())
                .createdAt(formatter.convert(report.getCreatedAt()))
                .status(report.getStatus())
                .reporter(report.getReporter())
                .post(report.getPost())
                .build();
    }

    public static List<ReportDto> from(List<Report> reports, DateConverter formatter) {
        return reports.stream()
                .map(report -> from(report, formatter))
                .collect(Collectors.toList());
    }
}
