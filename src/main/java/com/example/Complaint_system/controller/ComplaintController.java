package com.example.Complaint_system.controller;

import com.example.Complaint_system.entity.Complaint;
import com.example.Complaint_system.repository.ComplaintRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class ComplaintController {

    private final ComplaintRepository complaintRepository;

    public ComplaintController(ComplaintRepository complaintRepository) {
        this.complaintRepository = complaintRepository;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("complaint", new Complaint());
        return "index";
        
    }

    @PostMapping("/submit")
    public String submitComplaint(
            @ModelAttribute Complaint complaint,
            Model model) {

        complaint.setStatus("Pending");
        complaintRepository.save(complaint);

        model.addAttribute("message",
                "Complaint submitted successfully!");

        return "success";
            }
                @GetMapping("/complaints")
    public String viewComplaints(Model model) {
        model.addAttribute("complaints", complaintRepository.findAll());
        return "complaints";
    }
    @GetMapping("/resolve/{id}")
public String resolveComplaint(@PathVariable Long id) {
Complaint complaint = complaintRepository.findById(id).orElse(null);
if (complaint != null) {
complaint.setStatus("Resolved");
complaintRepository.save(complaint);
}
return "redirect:/complaints";
}
@GetMapping("/delete/{id}")
public String deleteComplaint(@PathVariable Long id) {
complaintRepository.deleteById(id);
return "redirect:/complaints";
}
}

