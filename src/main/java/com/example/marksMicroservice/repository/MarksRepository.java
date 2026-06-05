package com.example.marksMicroservice.repository;

import com.example.marksMicroservice.entity.Marks;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MarksRepository extends JpaRepository<Marks, Long> {
    Optional<Marks> findByStudentId(Long studentId);
}
