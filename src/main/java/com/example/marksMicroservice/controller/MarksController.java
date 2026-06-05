package com.example.marksMicroservice.controller;

import com.example.marksMicroservice.entity.Marks;
import com.example.marksMicroservice.service.MarksService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/marks")
public class MarksController {

    @Autowired
    private MarksService marksService;

    @PostMapping
    public ResponseEntity<Marks> createMarks(@RequestBody Marks marks) {
        Marks savedMarks = marksService.createMarks(marks);
        return new ResponseEntity<>(savedMarks, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Marks> getMarksById(@PathVariable Long id) {
        Marks marks = marksService.getMarksById(id);
        return ResponseEntity.ok(marks);
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<Marks> getMarksByStudentId(@PathVariable Long studentId) {
        Marks marks = marksService.getMarksByStudentId(studentId);
        return ResponseEntity.ok(marks);
    }
}
