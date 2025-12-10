package com.deepika.ResolveIt.service;

import com.deepika.ResolveIt.entity.Complaint;
import com.deepika.ResolveIt.entity.User;
import com.deepika.ResolveIt.repository.ComplaintRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class ComplaintService {

    private final ComplaintRepository complaintRepository;

    public ComplaintService(ComplaintRepository complaintRepository) {
        this.complaintRepository = complaintRepository;
    }

    public Complaint submitComplaint(
            String title,
            String description,
            String urgency,
            MultipartFile file,
            boolean anonymous,
            User user
    ) throws IOException {

        Complaint complaint = new Complaint();
        complaint.setTitle(title);
        complaint.setDescription(description);
        complaint.setUrgency(urgency);
        complaint.setAnonymous(anonymous);
        complaint.setCreatedAt(LocalDateTime.now());

        if (!anonymous) {
            complaint.setUser(user);
        }

        String number = "CMP-" +
                LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));

        complaint.setComplaintNumber(number);

        if (!file.isEmpty()) {
            String uploadDir = new File("uploads").getAbsolutePath() + File.separator;
            File folder = new File(uploadDir);
            if (!folder.exists()) folder.mkdirs();

            String filePath = uploadDir + number + "_" + file.getOriginalFilename();
            file.transferTo(new File(filePath));

            complaint.setFilePath(filePath);
        }

        return complaintRepository.save(complaint);
    }
}

