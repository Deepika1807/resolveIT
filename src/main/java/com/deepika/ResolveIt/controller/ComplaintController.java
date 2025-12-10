package com.deepika.ResolveIt.controller;

import com.deepika.ResolveIt.entity.User;
import com.deepika.ResolveIt.service.ComplaintService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/complaint")
public class ComplaintController {

    private final ComplaintService complaintService;

    public ComplaintController(ComplaintService complaintService) {
        this.complaintService = complaintService;
    }


    @GetMapping
    public String complaintForm() {
        return "complaintForm";
    }

    @PostMapping
    public String submitComplaint(
            @RequestParam String title,
            @RequestParam String description,
            @RequestParam String urgency,
            @RequestParam(defaultValue = "false") boolean anonymous,
            @RequestParam MultipartFile file,
            @AuthenticationPrincipal User user,
            Model model
    ) throws Exception {

        if (user == null) {
            anonymous = true;
        }

        var complaint = complaintService.submitComplaint(
                title, description, urgency, file, anonymous, user
        );

        model.addAttribute("complaintNumber", complaint.getComplaintNumber());
        return "complaintSuccess";
    }
}
