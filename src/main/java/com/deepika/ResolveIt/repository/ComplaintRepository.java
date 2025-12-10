package com.deepika.ResolveIt.repository;

import com.deepika.ResolveIt.entity.Complaint;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ComplaintRepository extends JpaRepository<Complaint, Long> {
}
