package org.example.semestrovka.services.Impl;

import jakarta.transaction.Transactional;
import org.example.semestrovka.converters.DateConverter;
import org.example.semestrovka.dto.ReportDto;
import org.example.semestrovka.dto.ReportForm;
import org.example.semestrovka.models.Post;
import org.example.semestrovka.models.Report;
import org.example.semestrovka.models.User;
import org.example.semestrovka.models.enam.ReportStatus;
import org.example.semestrovka.repository.PostRepository;
import org.example.semestrovka.repository.ReportRepository;
import org.example.semestrovka.repository.UserRepository;
import org.example.semestrovka.services.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReportServiceImpl implements ReportService {
    private static final Logger log = LoggerFactory.getLogger(ReportServiceImpl.class);

    @Autowired
    private ReportRepository reportRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PostRepository postRepository;
    @Autowired
    private DateConverter dateConverter;

    @Override
    @Transactional
    public Long addReport(ReportForm reportForm, Long postId, String name) {
        try {
            User reporter = userRepository.findByUsername(name)
                    .orElseThrow(() -> {
                        log.error("Пользователь {} не найден", name);
                        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Пользователь " + name + " не найден");
                    });

            Post post = postRepository.findById(postId)
                    .orElseThrow(() -> {
                        log.error("Пост {} не найден", postId);
                        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Пост с ID " + postId + " не найден");
                    });

            Report report = Report.builder()
                    .reporter(reporter)
                    .post(post)
                    .reason(reportForm.getReason())
                    .status(ReportStatus.PENDING)
                    .createdAt(LocalDateTime.now())
                    .build();

            try {
                reportRepository.save(report);
                log.info("{} пожаловался на пост {}", name, postId);
                return report.getId();
            } catch (Exception e) {
                log.error("Ошибка создания жалобы: {}", e.getMessage());
                throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Ошибка при создании жалобы");
            }
        } catch (ResponseStatusException e) {
            throw e;
        } catch (Exception e) {
            log.error("Ошибка: {}", e.getMessage());
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Ошибка при создании жалобы");
        }
    }

    @Override
    public List<ReportDto> getAllReports() {
        try {
            List<Report> reports = reportRepository.findAll();
            log.info("Получены все жалобы");
            return ReportDto.from(reports, dateConverter);
        } catch (Exception e) {
            log.error("Ошибка получения жалоб: {}", e.getMessage());
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Ошибка при получении списка жалоб");
        }
    }

    @Override
    public void acceptReport(Long reportId) {
        try {
            Report report = reportRepository.findById(reportId)
                    .orElseThrow(() -> {
                        log.error("Жалоба {} не найдена", reportId);
                        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Жалоба с ID " + reportId + " не найдена");
                    });

            try {
                Post post = report.getPost();
                postRepository.delete(post);
                reportRepository.delete(report);
                log.info("Принята жалоба {}, удален пост {}", reportId, post.getId());
            } catch (Exception e) {
                log.error("Ошибка принятия жалобы {}: {}", reportId, e.getMessage());
                throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Ошибка при обработке жалобы");
            }
        } catch (ResponseStatusException e) {
            throw e;
        } catch (Exception e) {
            log.error("Ошибка: {}", e.getMessage());
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Ошибка при обработке жалобы");
        }
    }

    @Override
    public void rejectReport(Long reportId) {
        try {
            Report report = reportRepository.findById(reportId)
                    .orElseThrow(() -> {
                        log.error("Жалоба {} не найдена", reportId);
                        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Жалоба с ID " + reportId + " не найдена");
                    });

            try {
                report.setStatus(ReportStatus.REJECTED);
                reportRepository.save(report);
                log.info("Отклонена жалоба {}", reportId);
            } catch (Exception e) {
                log.error("Ошибка отклонения жалобы {}: {}", reportId, e.getMessage());
                throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Ошибка при отклонении жалобы");
            }
        } catch (ResponseStatusException e) {
            throw e;
        } catch (Exception e) {
            log.error("Ошибка: {}", e.getMessage());
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Ошибка при отклонении жалобы");
        }
    }

    @Override
    public void deleteReport(Long reportId) {
        try {
            if (!reportRepository.existsById(reportId)) {
                log.error("Жалоба {} не найдена", reportId);
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Жалоба с ID " + reportId + " не найдена");
            }

            try {
                reportRepository.deleteById(reportId);
                log.info("Удалена жалоба {}", reportId);
            } catch (Exception e) {
                log.error("Ошибка удаления жалобы {}: {}", reportId, e.getMessage());
                throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Ошибка при удалении жалобы");
            }
        } catch (ResponseStatusException e) {
            throw e;
        } catch (Exception e) {
            log.error("Ошибка: {}", e.getMessage());
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Ошибка при удалении жалобы");
        }
    }
}
