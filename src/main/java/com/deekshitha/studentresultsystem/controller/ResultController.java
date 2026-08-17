package com.deekshitha.studentresultsystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deekshitha.studentresultsystem.entity.Marks;
import com.deekshitha.studentresultsystem.repository.MarksRepository;

@RestController
@RequestMapping("/api/results")
public class ResultController {

    @Autowired private MarksRepository marksRepository;

    public static class ResultDTO {
        public int totalMarks;
        public int maxMarks;
        public double percentage;
        public String grade;
        public String status;
    }

    @PostMapping("/calculate/{studentId}")
    public ResponseEntity<ResultDTO> calculateResult(@PathVariable Long studentId) {
        List<Marks> marksList = marksRepository.findByStudentId(studentId);

        int totalMarks = 0;
        int maxMarks = 0;
        boolean anyFail = false;

        for (Marks m : marksList) {
            totalMarks += m.getMarksObtained();
            maxMarks += m.getSubject().getMaxMarks();
            if (m.getMarksObtained() < m.getSubject().getPassingMarks()) {
                anyFail = true;
            }
        }

        double percentage = maxMarks == 0 ? 0 : (totalMarks * 100.0) / maxMarks;

        String grade;
        if (percentage >= 90) grade = "A+";
        else if (percentage >= 80) grade = "A";
        else if (percentage >= 70) grade = "B";
        else if (percentage >= 60) grade = "C";
        else if (percentage >= 40) grade = "D";
        else grade = "F";

        ResultDTO dto = new ResultDTO();
        dto.totalMarks = totalMarks;
        dto.maxMarks = maxMarks;
        dto.percentage = percentage;
        dto.grade = grade;
        dto.status = anyFail ? "FAIL" : "PASS";

        return ResponseEntity.ok(dto);
    }
}