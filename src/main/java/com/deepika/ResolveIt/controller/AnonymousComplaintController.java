package com.deepika.ResolveIt.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AnonymousComplaintController {

    @GetMapping("/anonymousComplaint")
    public String anonymousForm() {
        return "complaintForm";
    }
}

