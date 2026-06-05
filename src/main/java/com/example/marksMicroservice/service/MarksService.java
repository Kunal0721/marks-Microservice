package com.example.marksMicroservice.service;

import com.example.marksMicroservice.entity.Marks;
import com.example.marksMicroservice.repository.MarksRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MarksService {

    @Autowired
    private MarksRepository marksRepository;

    public Marks createMarks(Marks marks) {
        return marksRepository.save(marks);
    }

    public Marks getMarksById(Long id) {
        return marksRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Marks not found with ID: " + id));
    }

    public Marks getMarksByStudentId(Long studentId) {
        return marksRepository.findByStudentId(studentId)
                .orElseThrow(() -> new RuntimeException("Marks not found for Student ID: " + studentId));
    }
}
