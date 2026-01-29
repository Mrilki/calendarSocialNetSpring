package org.example.semestrovka.controllers;

import org.example.semestrovka.services.ReportService;
import org.example.semestrovka.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin/report")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    @Autowired
    ReportService reportService;
    @Autowired
    private UserService userService;

    @GetMapping
    public String allReport(Model model) {
        model.addAttribute("reports", reportService.getAllReports());
        String currentUsername = SecurityContextHolder.getContext().getAuthentication().getName();
        model.addAttribute("currentUserId", userService.getUserByUsername(currentUsername).getId());
        return "admin_report_page";
    }

    @PostMapping("/{id}/accept")
    @PreAuthorize("hasRole('ADMIN')")
    public String acceptReport(@PathVariable Long id) {
        reportService.acceptReport(id);
        return "redirect:/admin/report";
    }

    @PostMapping("/{id}/reject")
    @PreAuthorize("hasRole('ADMIN')")
    public String rejectReport(@PathVariable Long id) {
        System.out.println("fdsfhudskfsdbkfbs");
        reportService.rejectReport(id);
        return "redirect:/admin/report";
    }

    @PostMapping("/{id}/delete")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteReport(@PathVariable Long id) {
        reportService.deleteReport(id);
        return "redirect:/admin/report";
    }
}
